package com.pdmcourse2026.basictemplate.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.pdmcourse2026.basictemplate.BasicTemplateApplication
import com.pdmcourse2026.basictemplate.data.repositories.OptionRepository
import com.pdmcourse2026.basictemplate.model.Opcion
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HomeViewModel(
    private val optionRepository: OptionRepository,
    private val questionId: Int
) : ViewModel() {

    val opciones: StateFlow<List<Opcion>> = optionRepository.getOptions(questionId)
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    private val _votedOptionId = MutableStateFlow<Int?>(null)
    val votedOptionId = _votedOptionId.asStateFlow()

    fun votar(opcion: Opcion) {
        viewModelScope.launch {
            try {
                val opcionVotada = opcion.copy(votes = opcion.votes + 1)
                optionRepository.voteOption(opcionVotada)
                _votedOptionId.value = opcion.id
            } catch (e: Exception) { e.printStackTrace() }
        }
    }

    fun addOption(name: String, imageUrl: String) {
        viewModelScope.launch {
            optionRepository.addOption(name, imageUrl, questionId)
        }
    }

    companion object {
        fun provideFactory(questionId: Int) = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as BasicTemplateApplication
                HomeViewModel(app.appProvider.provideOptionRepository(), questionId)
            }
        }
    }
}