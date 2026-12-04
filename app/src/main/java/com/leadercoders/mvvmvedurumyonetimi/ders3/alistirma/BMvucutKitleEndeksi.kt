package com.leadercoders.mvvmvedurumyonetimi.ders3.alistirma

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class BMvucutKitleEndeksi : ViewModel() {
    private val _kilo = MutableStateFlow("")
    val kilo: StateFlow<String> = _kilo.asStateFlow()

    private val _boy = MutableStateFlow("")
    val boy: StateFlow<String> = _boy.asStateFlow()

    private val _durumMesaj = MutableStateFlow("")
    val durumMesaj: StateFlow<String> = _durumMesaj.asStateFlow()

    private val _bmiSonuc = MutableStateFlow("")
    val bmiSonuc: StateFlow<String> = _bmiSonuc.asStateFlow()

    fun kiloDegisti(yeniKilo: String){
        _kilo.value = yeniKilo
    }
    fun boyDegisti(yeniBoy: String){
        _boy.value = yeniBoy
    }

    fun BmiHesala() {
        val kiloDegeri = _kilo.value.toDoubleOrNull()
        val boyCM = _boy.value.toDoubleOrNull()


        if (kiloDegeri == null || boyCM == null || kiloDegeri <= 0 || boyCM<=0){
            _bmiSonuc.value = "-"
            _durumMesaj.value = "eksik değer girildi"
        return
        }
        val boyMetre = boyCM/100.0
        val hamBmi = kiloDegeri / (boyMetre * boyMetre)
        val duzenlenmisBmi = (hamBmi*1).toInt() /1.0
 _bmiSonuc.value = "$duzenlenmisBmi"
     _durumMesaj.value = when {
            duzenlenmisBmi < 18.5 -> "zayıf"
duzenlenmisBmi < 24.5 -> "ideal"
         duzenlenmisBmi <30 -> "fazla"
         else -> "obezite y@paci"

        }
    }

    fun temizle(){
        _kilo.value = ""
        _boy.value = ""
        _durumMesaj.value = "Kilo ve boy girin"
        _bmiSonuc.value = "-"
    }
}