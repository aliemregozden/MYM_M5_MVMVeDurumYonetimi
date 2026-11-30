package com.leadercoders.mvvmvedurumyonetimi.ders2

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun D523_SuTakipEkrani(
    modifier: Modifier = Modifier,
    viewModel: D522_SuTakipVeVievmodel = viewModel()
) {
    val bardakSayisi by viewModel.icilenBardak.collectAsState()
    val hedefTamamlandiMi = bardakSayisi >= viewModel.gunlukHedef
    val kalanBardak = viewModel.gunlukHedef - bardakSayisi
    Column(
        modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                if (!hedefTamamlandiMi) {
                    Color(0xFF00BCD4)
                } else {
                    Color(0xFFF44336)
                }
            )
        ) {
            Column(
                Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                Text(
                    "\uD83D\uDCA7 $bardakSayisi Bardak",
                    fontSize = 40.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (!hedefTamamlandiMi) Color.Black else Color.Red
                )
                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = if (hedefTamamlandiMi) {
                        "Hedef tamam!"
                    } else {
                        "Hedefe $kalanBardak bardak kaldı"
                    }
                )

            }
            Button(
                onClick = { viewModel.bardakEKle() }
            ) {
                Text("1 bardak su ekle")
            }

            Button(onClick = { viewModel.bardaklariSifirla() }) {
                Text("Bardaklarımı sıfırla")
            }

        }

    }
}