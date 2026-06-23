package com.example.hubappscompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class Tela {
    MENU, CONTADOR, CONVERSOR, DADO
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var telaAtual by remember { mutableStateOf(Tela.MENU) }

            when (telaAtual) {
                Tela.MENU -> TelaMenu(onNavegar = { destino -> telaAtual = destino })
                Tela.CONTADOR -> TelaContador(onVoltar = { telaAtual = Tela.MENU })
                Tela.CONVERSOR -> TelaConversor(onVoltar = { telaAtual = Tela.MENU })
                Tela.DADO -> TelaDado(onVoltar = { telaAtual = Tela.MENU })
            }
        }
    }
}

@Composable
fun TelaMenu(onNavegar: (Tela) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8FAFC))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Hub de Exercícios Compose",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1E3A8A)
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = { onNavegar(Tela.CONTADOR) },
            modifier = Modifier.fillMaxWidth(0.8f)
        ) {
            Text("1. Contador de Cliques")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = { onNavegar(Tela.CONVERSOR) },
            modifier = Modifier.fillMaxWidth(0.8f),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0284C7))
        ) {
            Text("2. Conversor de Temperatura")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = { onNavegar(Tela.DADO) },
            modifier = Modifier.fillMaxWidth(0.8f),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF059669))
        ) {
            Text("3. Dado Virtual")
        }
    }
}

@Composable
fun TelaContador(onVoltar: () -> Unit) {
    var cliques by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Contador de Cliques",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Cliques: $cliques",
            fontSize = 36.sp,
            color = Color(0xFF3B82F6)
        )
        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = { cliques++ }) {
            Text("Incrementar (+1)")
        }
        Spacer(modifier = Modifier.height(48.dp))
        OutlinedButton(onClick = onVoltar) {
            Text("Voltar ao Menu")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaConversor(onVoltar: () -> Unit) {
    var celsiusInput by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Conversor de Temperatura",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0284C7)
        )
        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = celsiusInput,
            onValueChange = { celsiusInput = it },
            label = { Text("Graus Celsius (°C)") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(0.8f)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val celsius = celsiusInput.toDoubleOrNull()
                if (celsius != null) {
                    val fahrenheit = (celsius * 1.8) + 32
                    resultado = "$celsius °C equivale a $fahrenheit °F"
                } else {
                    resultado = "Por favor, digite um número válido."
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0284C7))
        ) {
            Text("Converter para Fahrenheit")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = resultado,
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(48.dp))
        OutlinedButton(onClick = onVoltar) {
            Text("Voltar ao Menu")
        }
    }
}

@Composable
fun TelaDado(onVoltar: () -> Unit) {
    var valorDado by remember { mutableStateOf("Toque para jogar") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Rolagem de Dado",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF059669)
        )

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = valorDado,
            fontSize = if (valorDado.length > 2) 24.sp else 72.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1F2937)
        )

        if (valorDado == "6") {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Sorte grande! Valor máximo!",
                color = Color(0xFF059669),
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {
                val sorteio = (1..6).random()
                valorDado = sorteio.toString()
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF059669))
        ) {
            Text("Rolar Dado")
        }

        Spacer(modifier = Modifier.height(48.dp))
        OutlinedButton(onClick = onVoltar) {
            Text("Voltar ao Menu")
        }
    }
}