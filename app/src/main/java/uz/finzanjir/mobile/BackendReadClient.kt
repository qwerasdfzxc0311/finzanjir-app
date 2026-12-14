package uz.finzanjir.mobile

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

data class BackendHealth(
    val status: String,
    val service: String,
    val dataMode: String,
    val authMode: String,
    val storageBackend: String,
    val storageDurability: String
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
        val connection = (endpoint.openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            connectTimeout = 5_000
            readTimeout = 7_000
            useCaches = false
            setRequestProperty("Accept", "application/json")
        }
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
