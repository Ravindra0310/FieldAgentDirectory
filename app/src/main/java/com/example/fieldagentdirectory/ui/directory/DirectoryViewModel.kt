package com.example.fieldagentdirectory.ui.directory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.example.fieldagentdirectory.domain.usecase.GetAgentsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class DirectoryViewModel @Inject constructor(
    getAgentsUseCase: GetAgentsUseCase
) : ViewModel() {
    val agents = getAgentsUseCase().cachedIn(viewModelScope)
}