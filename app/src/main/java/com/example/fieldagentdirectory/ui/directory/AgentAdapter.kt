package com.example.fieldagentdirectory.ui.directory

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.paging.PagingDataAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import coil.load
import coil.transform.CircleCropTransformation
import com.example.fieldagentdirectory.domain.model.Agent
import com.example.fieldagentdirectory.databinding.ItemAgentBinding

class AgentAdapter(private val onClick: (Agent) -> Unit) :
    PagingDataAdapter<Agent, AgentAdapter.AgentViewHolder>(AGENT_COMPARATOR) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AgentViewHolder {
        val binding = ItemAgentBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return AgentViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AgentViewHolder, position: Int) {
        getItem(position)?.let { holder.bind(it) }
    }

    inner class AgentViewHolder(private val binding: ItemAgentBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(agent: Agent) {
            binding.apply {
                tvName.text = "${agent.firstName} ${agent.lastName}"
                tvRole.text = agent.jobTitle
                ivAvatar.load(agent.imageUrl) {
                    crossfade(true)
                    transformations(CircleCropTransformation())
                }
                root.setOnClickListener { onClick(agent) }
            }
        }
    }

    companion object {
        private val AGENT_COMPARATOR = object : DiffUtil.ItemCallback<Agent>() {
            override fun areItemsTheSame(oldItem: Agent, newItem: Agent) = oldItem.id == newItem.id
            override fun areContentsTheSame(oldItem: Agent, newItem: Agent) = oldItem == newItem
        }
    }
}