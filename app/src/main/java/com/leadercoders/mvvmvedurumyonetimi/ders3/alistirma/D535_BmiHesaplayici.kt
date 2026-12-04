package com.leadercoders.mvvmvedurumyonetimi.ders3.alistirma

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun D535_BmiHesaplayici_(
    modifier: Modifier = Modifier,
    viewModel: BMvucutKitleEndeksi = viewModel()
) {
    //değişkenler
val kilo by viewModel.kilo.collectAsState()
    val boy by viewModel.boy.collectAsState()
    val bmiSonuc by viewModel.bmiSonuc.collectAsState()
    val durumMesaj by viewModel.durumMesaj.collectAsState()


    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "⚖️ BMI Hesaplayıcı",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = kilo,
            onValueChange = {viewModel.kiloDegisti(it) },
            label = { Text("Kilonuz (kg)") },
            placeholder = { Text("Örn: 70") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = boy,
            onValueChange = { viewModel.boyDegisti(it) },
            label = { Text("Boyunuz (cm)") },
            placeholder = { Text("Örn: 175") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {viewModel.BmiHesala() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Hesapla",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer
            )
        ) {
            Column(
                modifier = Modifier
                    .padding(20.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "BMI: $bmiSonuc",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = durumMesaj,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
                Spacer(modifier = Modifier.height(16.dp))
                OutlinedButton(
                    onClick = { viewModel.temizle() },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Temizle")
                }
            }
        }
    }
}
