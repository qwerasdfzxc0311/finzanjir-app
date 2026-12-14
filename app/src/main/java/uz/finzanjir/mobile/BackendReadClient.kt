package uz.finzanjir.mobile

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.URL
import javax.net.ssl.HttpsURLConnection

data class BackendHealth(
    val status: String,
    val service: String,
    val dataMode: String,
    val authMode: String,
    val storageBackend: String,
    val storageDurability: String
)

data class BackendBootstrap(
    val apiVersion: String,
    val stage: String,
    val sourceApproval: String,
    val productionCertified: Boolean,
    val layerCount: Int,
    val citizenPortal: Boolean,
    val citizenAuthentication: Boolean,
    val bankIntegration: Boolean,
    val productionWrites: Boolean,
    val transactionBlocking: Boolean,
    val transactionFreezing: Boolean,
    val transactionReversal: Boolean,
    val automatedRecovery: Boolean
)

data class BackendLayer(
    val id: String,
    val name: String,
    val status: String,
    val statusDetail: String,
    val nextGate: String
)

data class BackendLayerCatalog(
    val architectureVersion: String,
    val stage: String,
    val sourceApproval: String,
    val productionCertified: Boolean,
    val bankIntegration: String,
    val transactionActions: String,
    val layerCount: Int,
    val statusCounts: Map<String, Int>,
    val layers: List<BackendLayer>
)

data class BackendSignal(
    val id: String,
    val name: String,
    val logic: String,
    val sourceTier: String,
    val status: String
)

data class BackendSignalCatalog(
    val registryVersion: String,
    val baseSignalCount: Int,
    val smallSignalExampleCount: Int,
    val advancedSignalCount: Int,
    val formalSignalsActive: Boolean,
    val weightsCalibrated: Boolean,
    val approvalRequired: Boolean,
    val note: String,
    val baseSignals: List<BackendSignal>
)


data class DemoBankCard(
    val cardRef: String, val bankName: String, val productName: String,
    val network: String, val maskedPan: String, val last4: String,
    val currency: String, val status: String, val availableBalance: Long
)
data class DemoBankTransaction(
    val transactionRef: String, val cardRef: String, val occurredAt: String,
    val merchant: String, val direction: String, val amount: Long,
    val currency: String, val status: String
)
data class DemoBankOverview(
    val providerName: String, val connectionStatus: String, val isLiveConnection: Boolean,
    val cards: List<DemoBankCard>, val transactions: List<DemoBankTransaction>,
    val totalDemoBalance: Long
)

data class DemoBankAssessmentResult(
    val transactionRef: String,
    val score: Int,
    val band: String,
    val caseId: String?,
    val caseStatus: String?,
    val caseRecommended: Boolean,
    val authorityBoundary: String
)

// All bank-preview calls are read-only and target the explicitly synthetic sandbox endpoint.
object BackendReadClient {
    /**
     * Read-only HTTPS GET. No identity, card, transaction or customer data is sent.
     * Unknown response fields are ignored; missing fields remain visibly unknown.
     */
    private fun getJson(baseUrl: String, path: String): JSONObject {
        require(baseUrl.startsWith("https://")) {
            "FINZANJIR backend URL must use HTTPS."
        }
        val endpoint = URL(baseUrl.trimEnd('/') + path)
        val connection = (endpoint.openConnection() as? HttpsURLConnection)
            ?: throw IllegalStateException("FINZANJIR backend must use HTTPS.")
        connection.instanceFollowRedirects = false
        connection.requestMethod = "GET"
        connection.connectTimeout = 5_000
        connection.readTimeout = 7_000
        connection.useCaches = false
        connection.setRequestProperty("Accept", "application/json")
        connection.setRequestProperty("Cache-Control", "no-store")
        try {
            val code = connection.responseCode
            if (code !in 200..299) {
                throw IllegalStateException("Backend HTTP $code")
            }
            val body = connection.inputStream.bufferedReader(Charsets.UTF_8).use { it.readText() }
            return JSONObject(body)
        } finally {
            connection.disconnect()
        }
    }



    suspend fun assessDemoTransaction(
        transactionRef: String,
        baseUrl: String = BuildConfig.FINZANJIR_API_BASE_URL
    ): DemoBankAssessmentResult = withContext(Dispatchers.IO) {
        require(transactionRef.matches(Regex("^SYN-TXN-[A-Za-z0-9-]+$"))) {
            "Only known synthetic demo transaction references are accepted."
        }
        require(baseUrl.startsWith("https://")) {
            "FINZANJIR backend URL must use HTTPS."
        }
        val endpoint = URL(baseUrl.trimEnd('/') +
            "/api/v1/demo-bank/transactions/$transactionRef/assess")
        val connection = endpoint.openConnection() as? HttpsURLConnection
            ?: throw IllegalStateException("FINZANJIR backend must use HTTPS.")
        connection.instanceFollowRedirects = false
        connection.requestMethod = "POST"
        connection.connectTimeout = 5_000
        connection.readTimeout = 7_000
        connection.doOutput = true
        connection.useCaches = false
        connection.setRequestProperty("Accept", "application/json")
        connection.setRequestProperty("Content-Type", "application/json")
        connection.setRequestProperty("Cache-Control", "no-store")
        val payload = JSONObject()
            .put("synthetic", true)
            .put("threshold", 61)
            .put("features", JSONObject()
                .put("amount_deviation", true)
                .put("new_device", true)
                .put("new_recipient", true)
                .put("rapid_outflow", true))
        try {
            connection.outputStream.use { it.write(payload.toString().toByteArray(Charsets.UTF_8)) }
            val code = connection.responseCode
            if (code !in 200..299) {
                throw IllegalStateException("Backend HTTP $code")
            }
            val body = connection.inputStream.bufferedReader(Charsets.UTF_8).use { it.readText() }
            val json = JSONObject(body)
            val risk = json.optJSONObject("risk") ?: JSONObject()
            val caseObject = json.optJSONObject("case")
            DemoBankAssessmentResult(
                transactionRef = json.optString("transaction_ref", transactionRef),
                score = risk.optInt("score", 0),
                band = risk.optString("band", "UNKNOWN"),
                caseId = caseObject?.optString("case_id")?.takeIf { it.isNotBlank() },
                caseStatus = caseObject?.optString("status")?.takeIf { it.isNotBlank() },
                caseRecommended = risk.optBoolean("case_recommended", false),
                authorityBoundary = json.optString("authority_boundary",
                    "Synthetic assessment only; no bank-side action.")
            )
        } finally {
            connection.disconnect()
        }
    }


    suspend fun demoBankOverview(baseUrl: String = BuildConfig.FINZANJIR_API_BASE_URL): DemoBankOverview =
        withContext(Dispatchers.IO) {
            val json = getJson(baseUrl, "/api/v1/demo-bank/overview")
            val provider = json.optJSONObject("provider") ?: JSONObject()
            val summary = json.optJSONObject("summary") ?: JSONObject()
            val cardArray = json.optJSONArray("cards")
            val cards = (0 until (cardArray?.length() ?: 0)).mapNotNull { index ->
                val item = cardArray?.optJSONObject(index) ?: return@mapNotNull null
                DemoBankCard(
                    cardRef = item.optString("card_ref", ""),
                    bankName = item.optString("bank_name", "Demo Bank"),
                    productName = item.optString("product_name", "Demo"),
                    network = item.optString("network", "UNKNOWN"),
                    maskedPan = item.optString("masked_pan", "**** **** **** ${item.optString("last4", "----")}"),
                    last4 = item.optString("last4", "----"),
                    currency = item.optString("currency", "UZS"),
                    status = item.optString("status", "UNKNOWN"),
                    availableBalance = item.optLong("available_balance", 0L)
                )
            }
            val txnArray = json.optJSONArray("transactions")
            val transactions = (0 until (txnArray?.length() ?: 0)).mapNotNull { index ->
                val item = txnArray?.optJSONObject(index) ?: return@mapNotNull null
                DemoBankTransaction(
                    transactionRef = item.optString("transaction_ref", ""),
                    cardRef = item.optString("card_ref", ""),
                    occurredAt = item.optString("occurred_at", ""),
                    merchant = item.optString("merchant", "Noma'lum"),
                    direction = item.optString("direction", "unknown"),
                    amount = item.optLong("amount", 0L),
                    currency = item.optString("currency", "UZS"),
                    status = item.optString("status", "UNKNOWN")
                )
            }
            DemoBankOverview(
                providerName = provider.optString("display_name", "FINZANJIR Demo Bank"),
                connectionStatus = provider.optString("connection_status", "DEMO_ONLY"),
                isLiveConnection = provider.optBoolean("is_live_connection", false),
                cards = cards,
                transactions = transactions,
                totalDemoBalance = summary.optLong("total_demo_balance", 0L)
            )
        }


    suspend fun health(baseUrl: String = BuildConfig.FINZANJIR_API_BASE_URL): BackendHealth =
        withContext(Dispatchers.IO) {
            val json = getJson(baseUrl, "/api/health")
            BackendHealth(
                status = json.optString("status", "unknown"),
                service = json.optString("service", "FINZANJIR"),
                dataMode = json.optString("data_mode", "unknown"),
                authMode = json.optString("auth_mode", "unknown"),
                storageBackend = json.optString("storage_backend", "unknown"),
                storageDurability = json.optString("storage_durability", "unknown")
            )
        }

    suspend fun bootstrap(baseUrl: String = BuildConfig.FINZANJIR_API_BASE_URL): BackendBootstrap =
        withContext(Dispatchers.IO) {
            val json = getJson(baseUrl, "/api/v1/mobile/bootstrap")
            val architecture = json.optJSONObject("architecture") ?: JSONObject()
            val capabilities = json.optJSONObject("capabilities") ?: JSONObject()
            BackendBootstrap(
                apiVersion = json.optString("api_version", "unknown"),
                stage = architecture.optString("stage", "unknown"),
                sourceApproval = architecture.optString("source_approval", "unknown"),
                productionCertified = architecture.optBoolean("production_certified", false),
                layerCount = architecture.optInt("layer_count", 0),
                citizenPortal = capabilities.optBoolean("citizen_portal", false),
                citizenAuthentication = capabilities.optBoolean("citizen_authentication", false),
                bankIntegration = capabilities.optBoolean("bank_integration", false),
                productionWrites = capabilities.optBoolean("production_writes", false),
                transactionBlocking = capabilities.optBoolean("transaction_blocking", false),
                transactionFreezing = capabilities.optBoolean("transaction_freezing", false),
                transactionReversal = capabilities.optBoolean("transaction_reversal", false),
                automatedRecovery = capabilities.optBoolean("automated_recovery", false)
            )
        }

    suspend fun layers(baseUrl: String = BuildConfig.FINZANJIR_API_BASE_URL): BackendLayerCatalog =
        withContext(Dispatchers.IO) {
            val json = getJson(baseUrl, "/api/layers")
            val array = json.optJSONArray("layers")
            val layers = (0 until (array?.length() ?: 0)).mapNotNull { index ->
                val item = array?.optJSONObject(index) ?: return@mapNotNull null
                BackendLayer(
                    id = item.optString("id", "unknown"),
                    name = item.optString("name", "Nomi noma’lum"),
                    status = item.optString("status", "unknown"),
                    statusDetail = item.optString("status_detail", "Holat tafsiloti berilmagan."),
                    nextGate = item.optString("next_gate", "Keyingi talab belgilanmagan.")
                )
            }
            val countsJson = json.optJSONObject("status_counts") ?: JSONObject()
            val counts = countsJson.keys().asSequence().associateWith { key ->
                countsJson.optInt(key, 0)
            }
            BackendLayerCatalog(
                architectureVersion = json.optString("architecture_version", "unknown"),
                stage = json.optString("stage", "unknown"),
                sourceApproval = json.optString("source_approval", "unknown"),
                productionCertified = json.optBoolean("production_certified", false),
                bankIntegration = json.optString("bank_integration", "unknown"),
                transactionActions = json.optString("transaction_actions", "unknown"),
                layerCount = json.optInt("layer_count", layers.size),
                statusCounts = counts,
                layers = layers
            )
        }

    suspend fun signals(baseUrl: String = BuildConfig.FINZANJIR_API_BASE_URL): BackendSignalCatalog =
        withContext(Dispatchers.IO) {
            val json = getJson(baseUrl, "/api/signals/registry")
            val activation = json.optJSONObject("risk_engine_activation") ?: JSONObject()
            val array = json.optJSONArray("base_signals")
            val signals = (0 until (array?.length() ?: 0)).mapNotNull { index ->
                val item = array?.optJSONObject(index) ?: return@mapNotNull null
                BackendSignal(
                    id = item.optString("id", "unknown"),
                    name = item.optString("name", "Nomi noma’lum"),
                    logic = item.optString("logic", "Tavsif berilmagan."),
                    sourceTier = item.optString("source_tier", "unknown"),
                    status = item.optString("status", "unknown")
                )
            }
            BackendSignalCatalog(
                registryVersion = json.optString("registry_version", "unknown"),
                baseSignalCount = json.optInt("base_signal_count", signals.size),
                smallSignalExampleCount = json.optInt("small_signal_example_count", 0),
                advancedSignalCount = json.optInt("advanced_signal_count", 0),
                formalSignalsActive = activation.optBoolean("formal_registry_signals_active", false),
                weightsCalibrated = activation.optBoolean("weights_calibrated", false),
                approvalRequired = activation.optBoolean("specialist_approval_required", true),
                note = activation.optString("note", "Manba holati noma’lum."),
                baseSignals = signals
            )
        }
}
