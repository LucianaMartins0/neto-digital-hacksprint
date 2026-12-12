package br.com.netodigital

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import br.com.netodigital.adapter.MessageAdapter
import br.com.netodigital.databinding.ActivityMainBinding
import br.com.netodigital.model.Message
import br.com.netodigital.service.GeminiService
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var messageAdapter: MessageAdapter


    private val apiKey = "COLE_SUA_CHAVE_AQUI"
    private val geminiService by lazy { GeminiService(apiKey) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())

            val ime = insets.getInsets(
                WindowInsetsCompat.Type.ime()
            )

            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                maxOf(systemBars.bottom, ime.bottom)
            )
            insets
        }

        setupRecyclerView()
        setupSendButton()
        setupSuggestionClicks()
        //loadTestMessages()
    }

    private fun setupRecyclerView() {
        messageAdapter = MessageAdapter(mutableListOf())

        binding.rvMessages.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = messageAdapter
        }
    }

    private fun setupSendButton() {
        binding.btnSend.setOnClickListener {
            sendMessage(binding.edtMessage.text.toString())
        }
    }

    private fun sendMessage(text: String) {
        val messageText = text.trim()

        if (messageText.isEmpty()) {
            return
        }

        val message = Message(
            content = messageText,
            isFromUser = true
        )

        messageAdapter.addMessage(message)

        binding.welcomeView.root.visibility = View.GONE
        binding.rvMessages.visibility = View.VISIBLE

        val loadingPosition = messageAdapter.itemCount

        messageAdapter.addMessage(
            Message(
                content = "",
                isFromUser = false,
                isLoading = true
            )
        )

        // Impede que o usuário digite uma nova mensagem enquanto o assistente prepara a resposta
        binding.edtMessage.isEnabled = false
        binding.btnSend.isEnabled = false

        binding.edtMessage.text.clear()

        binding.rvMessages.scrollToPosition(messageAdapter.itemCount - 1)

        lifecycleScope.launch {
            val respostaIA = geminiService.enviarMensagem(messageText)

            messageAdapter.updateMessage(
                loadingPosition,
                Message(
                    content = respostaIA,
                    isFromUser = false
                )
            )

            // Habilita novamente o campo de digitação depois do assistente responder
            binding.edtMessage.isEnabled = true
            binding.btnSend.isEnabled = true

            binding.rvMessages.scrollToPosition(messageAdapter.itemCount - 1)
        }
    }

    private fun setupSuggestionClicks() {

        binding.welcomeView.tvSuggestionWhatsapp.setOnClickListener {
            sendMessage(binding.welcomeView.tvSuggestionWhatsapp.text.toString())
        }

        binding.welcomeView.tvSuggestionWifi.setOnClickListener {
            sendMessage(binding.welcomeView.tvSuggestionWifi.text.toString())
        }

        binding.welcomeView.tvSuggestionVideo.setOnClickListener {
            sendMessage(binding.welcomeView.tvSuggestionVideo.text.toString())
        }
    }
}
