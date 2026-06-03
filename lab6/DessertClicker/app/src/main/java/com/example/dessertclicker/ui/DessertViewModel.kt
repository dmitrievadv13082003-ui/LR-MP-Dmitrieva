package com.example.dessertclicker.ui

import androidx.lifecycle.ViewModel
import com.example.dessertclicker.data.Datasource
import com.example.dessertclicker.model.Dessert
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class DessertViewModel : ViewModel() {
    private val desserts = Datasource.dessertList

    private val _uiState = MutableStateFlow(DessertUiState())
    val uiState: StateFlow<DessertUiState> = _uiState.asStateFlow()

    fun onDessertClicked() {
        val currentState = _uiState.value
        val updatedDessertsSold = currentState.dessertsSold + 1
        val dessertToShow = determineDessertToShow(updatedDessertsSold)

        _uiState.value = currentState.copy(
            revenue = currentState.revenue + currentState.currentDessertPrice,
            dessertsSold = updatedDessertsSold,
            currentDessertPrice = dessertToShow.price,
            currentDessertImageId = dessertToShow.imageId
        )
    }

    private fun determineDessertToShow(dessertsSold: Int): Dessert {
        var dessertToShow = desserts.first()
        for (dessert in desserts) {
            if (dessertsSold >= dessert.startProductionAmount) {
                dessertToShow = dessert
            } else {
                break
            }
        }
        return dessertToShow
    }
}
