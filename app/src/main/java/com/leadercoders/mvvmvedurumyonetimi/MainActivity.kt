package com.leadercoders.mvvmvedurumyonetimi

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.leadercoders.mvvmvedurumyonetimi.ders4.D544_GorevListesiViewModel
import com.leadercoders.mvvmvedurumyonetimi.ui.theme.GR01_MYM_M5_MVVMveDurumYonetimiTheme

class MainActivity : ComponentActivity() {
    @SuppressLint("ViewModelConstructorInComposable")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GR01_MYM_M5_MVVMveDurumYonetimiTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//Ders 1
                    //  D512_EkranDondurmeVeVeriKaybi(modifier = Modifier.padding(innerPadding))
                    //Ders2
                    //  D523_SuTakipEkrani(modifier = Modifier.padding(innerPadding))

                    //Ders3
                    // D534_NotHesaplaEkrani(modifier = Modifier.padding(innerPadding))
                    //     D535_BmiHesaplayici_(modifier = Modifier.padding(innerPadding))

                    //Ders4
                 //   D543_GorevListesiEkrani(modifier = Modifier.padding(innerPadding))
                    D544_GorevListesiViewModel(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

