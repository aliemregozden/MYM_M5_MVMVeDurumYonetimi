package com.leadercoders.mvvmvedurumyonetimi.ders4

import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class D544_GorevListesiViewModel(modifier: Modifier) : ViewModel() {
    private var siradakiId = 1
    private val _yeniGorevMetni = MutableStateFlow("")
    val yeniGorevMetni: StateFlow<String> = _yeniGorevMetni.asStateFlow()

    private val _gorevler = MutableStateFlow<List<Gorev>>(emptyList())
    val gorevler: StateFlow<List<Gorev>> = _gorevler.asStateFlow()

    fun metinDegisti(yeniMetin: String) {
        _yeniGorevMetni.value = yeniMetin
    }

    fun gorevEkle() {
        val metin = _yeniGorevMetni.value.trim()
        if (metin.isBlank()) {
            return
        }
        val guncelListe = _gorevler.value.toMutableList()
val yeniGorev = Gorev(id = siradakiId, baslik = metin)
        guncelListe.add(yeniGorev)
        _gorevler.value = guncelListe

        _yeniGorevMetni.value = ""
    }

    fun gorevSil(silinecekGorev: Gorev ) {
        val guncelListe = _gorevler.value.toMutableList()
        guncelListe.remove(silinecekGorev)
        _gorevler.value = guncelListe
    }
}