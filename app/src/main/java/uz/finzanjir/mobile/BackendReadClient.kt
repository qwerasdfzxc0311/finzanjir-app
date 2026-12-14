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

object BackendReadClient {
    /**
     * Read-only health probe. It sends no identity, card, transaction or customer data.
     * The URL is supplied at build time; HTTPS is required by the Android manifest.
     */
    suspend fun health(baseUrl: String = BuildConfig.FINZANJIR_API_BASE_URL): BackendHealth =
        withContext(Dispatchers.IO) {
            require(baseUrl.startsWith("https://")) {
                "FINZANJIR backend URL must use HTTPS."
            }
            val endpoint = URL(baseUrl.trimEnd('/') + "/api/health")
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
                val json = JSONObject(body)
                BackendHealth(
                    status = json.optString("status", "unknown"),
                    service = json.optString("service", "FINZANJIR"),
                    dataMode = json.optString("data_mode", "unknown"),
                    authMode = json.optString("auth_mode", "unknown"),
                    storageBackend = json.optString("storage_backend", "unknown"),
                    storageDurability = json.optString("storage_durability", "unknown")
                )
            } finally {
                connection.disconnect()
            }
        }
}
