package com.leadercoders.mvvmvedurumyonetimi.ders2

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class D522_SuTakipVeVievmodel : ViewModel() {
    val gunlukHedef = 8
    private val _icilenBardak = MutableStateFlow(0)
    val icilenBardak: StateFlow<Int> = _icilenBardak.asStateFlow()

    fun bardakEKle() {
        if (icilenBardak.value < gunlukHedef) {
            _icilenBardak.value++
        }


    }

    fun bardaklariSifirla() {
        _icilenBardak.value = 0
    }
}