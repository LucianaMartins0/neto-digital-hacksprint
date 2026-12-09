package br.com.netodigital

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import br.com.netodigital.adapter.MessageAdapter
import br.com.netodigital.databinding.ActivityMainBinding
import br.com.netodigital.model.Message
import android.os.Handler
import android.os.Looper

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var messageAdapter: MessageAdapter

    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) {v, insets ->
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

    private fun sendMessage(text: String){
        val messageText = text.trim()

        if (messageText.isEmpty()){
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
            Message (
                content = "",
                isFromUser = false,
                isLoading = true
            )
        )

        // Impede que o usuário digite uma nova mensagem enquanto o assisnte prepara a resposta
        binding.edtMessage.isEnabled = false
        binding.btnSend.isEnabled = false

        binding.edtMessage.text.clear()

        binding.rvMessages.scrollToPosition(messageAdapter.itemCount - 1)

        handler.postDelayed({
            messageAdapter.updateMessage(
                loadingPosition,
                Message(
                    content = """
                        Claro! Vou ensinar você a enviar uma foto pelo WhatsApp.

                        1. Abra o WhatsApp no seu celular.

                        2. Escolha a conversa da pessoa para quem deseja enviar a foto.

                        3. Toque no ícone de clipe ou no botão de adicionar anexo.

                        4. Escolha a opção Galeria e selecione a foto desejada.

                        5. Por último, toque no botão de enviar.

                        Pronto! Sua foto será enviada.
                    """.trimIndent(),
                    isFromUser = false
                )
            )

            //Habilita novamente o campo de digitação depois do assistente responder
            binding.edtMessage.isEnabled = true
            binding.btnSend.isEnabled = true

            binding.rvMessages.scrollToPosition(messageAdapter.itemCount - 1)
        }, 2000)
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