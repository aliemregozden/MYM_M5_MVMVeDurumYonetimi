package com.leadercoders.mvvmvedurumyonetimi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.leadercoders.mvvmvedurumyonetimi.ders1.D512_EkranDondurmeVeVeriKaybi
import com.leadercoders.mvvmvedurumyonetimi.ders2.D523_SuTakipEkrani
import com.leadercoders.mvvmvedurumyonetimi.ui.theme.GR01_MYM_M5_MVVMveDurumYonetimiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GR01_MYM_M5_MVVMveDurumYonetimiTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//Ders 1
                  //  D512_EkranDondurmeVeVeriKaybi(modifier = Modifier.padding(innerPadding))
                //Ders2
                    D523_SuTakipEkrani(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

