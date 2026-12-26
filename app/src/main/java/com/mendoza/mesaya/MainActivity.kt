package com.mendoza.mesaya

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.mendoza.mesaya.data.ReservasRepositoryEnMemoria
import com.mendoza.mesaya.domain.Reserva
import com.mendoza.mesaya.presentation.ReservasScreen
import com.mendoza.mesaya.presentation.ReservasViewModel
import com.mendoza.mesaya.ui.theme.MesaYaTheme
import java.time.LocalDateTime

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("MesaYa", "onCreate")
        enableEdgeToEdge()
        setContent {
            MesaYaTheme {
                val vm: ReservasViewModel = viewModel(factory = viewModelFactory {
                    initializer {
                        val ahora = LocalDateTime.now()
                        ReservasViewModel(
                            ReservasRepositoryEnMemoria(
                                listOf(
                                    Reserva(1, "La Casona", ahora.plusDays(1), 4),
                                    Reserva(2, "El Mercado", ahora.plusHours(1), 2)
                                )
                            )
                        )
                    }
                })
                Scaffold { margen ->
                    ReservasScreen(vm, Modifier.padding(margen))
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        Log.d("MesaYa", "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("MesaYa", "onPause")
    }
}