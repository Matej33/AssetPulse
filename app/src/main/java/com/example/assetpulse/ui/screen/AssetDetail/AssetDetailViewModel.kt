package com.example.assetpulse.ui.screen.AssetDetail

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.assetpulse.model.AssetDetailResponse
import com.example.assetpulse.network.RetrofitInstance
import kotlinx.coroutines.launch

class AssetDetailViewModel(
    saveStateHandle: SavedStateHandle
) : ViewModel() {

    private val assetId: String = checkNotNull(saveStateHandle["assetId"])
    var asset by mutableStateOf<AssetDetailResponse?>(null)
        private set
    var isLoading by mutableStateOf(false)
        private set
    init {
        loadAssetDetail()
    }

    fun loadAssetDetail() {
        viewModelScope.launch {
            isLoading = true
            try {
                asset = RetrofitInstance.apiService.getAssetDetails(assetId)
            } catch (e: Exception) {
                println("Chyba pri stahovani dat: ${e.message}")
            } finally {
                isLoading = false
            }
        }
    }

}