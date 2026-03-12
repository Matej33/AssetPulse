package com.example.assetpulse.ui.screen.MainScreen

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.assetpulse.model.Asset
import com.example.assetpulse.network.RetrofitInstance
import kotlinx.coroutines.launch

class AssetViewModel : ViewModel() {
    var assets by mutableStateOf<List<Asset>>(emptyList())
        private set

    var isLoading by mutableStateOf(false)
        private set

    init {
        loadAssets()
    }

    fun loadAssets() {
        viewModelScope.launch {
            isLoading = true
            try {
                val result = RetrofitInstance.apiService.getAssets()
                assets = result
            } catch (e: Exception) {
                println("Chyba: ${e.message}")
            } finally {
                isLoading = false
            }
        }
    }

}