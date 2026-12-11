package br.com.netodigital.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.viewbinding.ViewBinding
import br.com.netodigital.databinding.ItemMessageAssistantBinding
import br.com.netodigital.databinding.ItemMessageUserBinding
import br.com.netodigital.model.Message
import android.view.View
import io.noties.markwon.Markwon

class MessageAdapter (
    private val messages: MutableList<Message>
) : RecyclerView.Adapter<MessageAdapter.MessageViewHolder>(){

    companion object {
        private const val VIEW_TYPE_USER = 1
        private const val VIEW_TYPE_ASSISTANT = 2
    }

    class MessageViewHolder(private val binding: ViewBinding, private val markown: Markwon) : RecyclerView.ViewHolder(binding.root) {

        fun bind(message: Message) {
            when(binding) {
                is ItemMessageUserBinding -> {
                    binding.tvMessageText.text = message.content
                }
                is ItemMessageAssistantBinding -> {
                    if (message.isLoading) {
                        binding.loadingContainer.visibility = View.VISIBLE
                        binding.tvMessageText.visibility = View.GONE
                    } else {
                        binding.loadingContainer.visibility = View.GONE
                        binding.tvMessageText.visibility = View.VISIBLE
                        markown.setMarkdown(
                            binding.tvMessageText,
                            message.content
                        )
                    }
                }
            }
        }
    }

    override fun getItemViewType(position: Int): Int {
        return if (messages[position].isFromUser){
            VIEW_TYPE_USER
        } else {
            VIEW_TYPE_ASSISTANT
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MessageViewHolder {
        val inflater = LayoutInflater.from(parent.context)

        val binding = when (viewType) {
            VIEW_TYPE_USER -> {
                ItemMessageUserBinding.inflate(inflater, parent, false)
            }
            VIEW_TYPE_ASSISTANT -> {
                ItemMessageAssistantBinding.inflate(inflater, parent, false)
            }
            else -> throw IllegalArgumentException("Tipo de mensagem inválido")
        }
        val markwon = Markwon.create(parent.context)

        return MessageViewHolder(binding, markwon)
    }

    override fun onBindViewHolder(holder: MessageViewHolder, position: Int) {
        val message = messages[position]
        holder.bind(message)
    }

    override fun getItemCount(): Int {
        return messages.size
    }

    fun addMessage(message: Message) {
        messages.add(message)
        notifyItemInserted(messages.size - 1)
    }

    fun updateMessage(positon: Int, message: Message) {
        messages[positon] = message
        notifyItemChanged(positon)
    }
}