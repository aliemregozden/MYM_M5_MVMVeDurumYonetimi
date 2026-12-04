package com.leadercoders.mvvmvedurumyonetimi.ders3


import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class D532_NotHesaplamaViewModel : ViewModel() {
    private val _birinciNot = MutableStateFlow("")
    val birinciNot : StateFlow<String> = _birinciNot.asStateFlow()

    private val _ikinciNot = MutableStateFlow("")
    val ikinciNot : StateFlow<String> = _ikinciNot.asStateFlow()

    private val _ortalamaNot = MutableStateFlow("-")
    val ortalamaNot : StateFlow<String> = _ortalamaNot.asStateFlow()

    private val _durumMesaji = MutableStateFlow("")
    val durumMesaji : StateFlow<String> = _durumMesaji.asStateFlow()

    fun ortalamaHesapla(){
        val not1 = _birinciNot.value.toDoubleOrNull()
        val not2 = _ikinciNot.value.toDoubleOrNull()
        if (not1 == null || not2 == null){
            _ortalamaNot.value = "-"
            _durumMesaji.value = "Lütfen geçerli sayı girin"
            return
        }
    val ort = (not1 + not2) / 2.0
        _ortalamaNot.value ="$ort"
        _durumMesaji.value = if (ort >= 50){"geçti"}else {"Kaldı"}
    }
    fun temizle(){
        _birinciNot.value = ""
        _ikinciNot.value = ""
       _ortalamaNot.value = ""
        _durumMesaji.value = "Not gir önce"
    }
}