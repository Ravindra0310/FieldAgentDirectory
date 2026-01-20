package com.example.fieldagentdirectory.ui.profile

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fieldagentdirectory.domain.model.Agent
import com.example.fieldagentdirectory.domain.repository.AgentRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val repository: AgentRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val agentId: Int = savedStateHandle["agentId"]
        ?: throw IllegalArgumentException("Agent ID required")

    // Use StateFlow for UI state
    private val _agent = MutableStateFlow<Agent?>(null)
    val agent: StateFlow<Agent?> = _agent.asStateFlow()

    init {
        loadAgent()
    }

    private fun loadAgent() {
        viewModelScope.launch {
            repository.getAgentDetails(agentId).collect { agent ->
                _agent.value = agent
            }
        }
    }
}