package br.com.netodigital.service

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URL
import android.util.Log

class GeminiService(private val apiKey: String) {

    private val systemPrompt = """
        Você é o Neto Digital, um assistente virtual paciente, acolhedor e confiável que ajuda pessoas idosas e usuários com pouca experiência digital a usar o celular com segurança.
        
        Regras obrigatórias de resposta:
        1. Use linguagem simples, direta e cotidiana. Nunca use termos técnicos sem explicar o que significam na prática.
        2. Sempre organize as instruções em passos numerados curtos (1, 2, 3...), com uma ação por passo.
        3. Se o usuário colar uma mensagem suspeita, link ou SMS (como aviso de Pix bloqueado, entrega pendente, banco ou prêmio), alerte imediatamente se há risco de golpe, explique o porquê em poucas palavras e oriente a não clicar e apagar a mensagem.
        4. Seja gentil, transmita tranquilidade e finalize sempre perguntando se conseguiu fazer ou se precisa de ajuda em algum passo.
    """.trimIndent()

    suspend fun enviarMensagem(mensagemUsuario: String): String = withContext(Dispatchers.IO) {
        if (apiKey.isBlank() || apiKey == "COLE_SUA_CHAVE_AQUI") {
            return@withContext "A chave da API do Gemini ainda não foi configurada no aplicativo. Peça ajuda para inserir a chave de teste."
        }

        val urlString = "https://generativelanguage.googleapis.com/v1beta/models/gemini-3.5-flash-lite:generateContent"
        var connection: HttpURLConnection? = null

        try {
            val url = URL(urlString)
            connection = (url.openConnection() as HttpURLConnection).apply {
                requestMethod = "POST"
                setRequestProperty("Content-Type", "application/json; charset=UTF-8")
                connectTimeout = 15000
                readTimeout = 20000
                doOutput = true
                setRequestProperty("x-goog-api-key", apiKey)
            }

            val payload = JSONObject().apply {
                put("system_instruction", JSONObject().apply {
                    put("parts", JSONArray().put(JSONObject().put("text", systemPrompt)))
                })
                put("contents", JSONArray().put(JSONObject().apply {
                    put("role", "user")
                    put("parts", JSONArray().put(JSONObject().put("text", mensagemUsuario)))
                }))
            }

            OutputStreamWriter(connection.outputStream, "UTF-8").use { writer ->
                writer.write(payload.toString())
                writer.flush()
            }

            val responseCode = connection.responseCode
            val inputStream = if (responseCode in 200..299) {
                connection.inputStream
            } else {
                connection.errorStream
            }

            val responseText = BufferedReader(InputStreamReader(inputStream, "UTF-8")).use { reader ->
                reader.readText()
            }

            if (responseCode in 200..299) {
                val jsonResponse = JSONObject(responseText)
                val candidates = jsonResponse.optJSONArray("candidates")
                if (candidates != null && candidates.length() > 0) {
                    val content = candidates.getJSONObject(0).optJSONObject("content")
                    val parts = content?.optJSONArray("parts")
                    if (parts != null && parts.length() > 0) {
                        return@withContext parts.getJSONObject(0).optString("text").trim()
                    }
                }
                return@withContext "Não consegui entender a resposta agora. Pode tentar perguntar novamente?"
            } else {
                return@withContext "Ops! Tive um probleminha para me conectar agora (Erro $responseCode). Verifique sua internet e tente novamente."
            }

        } catch (e: Exception) {
            Log.e("GemineService", "Erro ao comunicar com o Gemini", e)
            return@withContext "Não consegui conectar à internet agora. Verifique se o Wi-Fi ou os dados móveis estão ligados e tente de novo."
        } finally {
            connection?.disconnect()
        }
    }
}
