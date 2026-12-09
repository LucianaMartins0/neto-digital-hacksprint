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

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var messageAdapter: MessageAdapter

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
            sendMessage()
        }
    }

    private fun sendMessage(){
        val messageText = binding.edtMessage.text.toString().trim()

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

        binding.edtMessage.text.clear()

        binding.rvMessages.scrollToPosition(messageAdapter.itemCount -1)
    }

    /*private fun loadTestMessages(){
        messageAdapter.addMessage(
            Message(
                content = "Como faço para enviar uma foto pelo WhatsApp?",
                isFromUser = true
            )
        )

        messageAdapter.addMessage(
            Message(
                content = "Claro! Vou ajudar você. Primeiro, abra o WhatsApp e escolha a conversa para a qual deseja enviar a foto.",
                isFromUser = false
            )
        )

        binding.welcomeView.root.visibility = View.GONE
        binding.rvMessages.visibility = View.VISIBLE
    }*/
}