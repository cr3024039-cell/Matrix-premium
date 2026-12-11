
package com.matrix.premium

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val MatrixBackground = Color(0xFF090812)
private val MatrixPurple = Color(0xFF8B5CF6)
private val MatrixGold = Color(0xFFD6B56D)
private val MatrixCard = Color(0xFF191525)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MatrixApp()
        }
    }
}

@Composable
fun MatrixApp() {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = MatrixPurple,
            secondary = MatrixGold,
            background = MatrixBackground,
            surface = MatrixCard
        )
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MatrixBackground
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(
                                Color(0xFF21143B),
                                MatrixBackground
                            )
                        )
                    )
                    .padding(20.dp)
            ) {
                Text(
                    text = "M",
                    color = MatrixGold,
                    fontSize = 42.sp,
                    fontWeight = FontWeight.Black
                )

                Text(
                    text = "MATRIX",
                    color = Color.White,
                    fontSize = 29.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 5.sp
                )

                Text(
                    text = "PREMIUM",
                    color = MatrixGold,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 4.sp
                )

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Tu mundo, organizado.",
                    color = Color.White,
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Organiza tu mundo. Domina tu tiempo.",
                    color = Color.LightGray,
                    fontSize = 13.sp
                )

                Spacer(modifier = Modifier.height(22.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MatrixCard
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                "BIENVENIDO",
                                color = MatrixGold,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                "Tu día comienza aquí",
                                color = Color.White,
                                fontSize = 16.sp
                            )
                        }

                        Text(
                            "✦",
                            color = MatrixGold,
                            fontSize = 32.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "MIS HERRAMIENTAS",
                    color = MatrixGold,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                )

                Spacer(modifier = Modifier.height(14.dp))

                val modules = listOf(
                    "✓" to "Tareas",
                    "✎" to "Notas",
                    "▦" to "Calendario",
                    "◷" to "Temporizador",
                    "★" to "Hábitos y metas",
                    "🛒" to "Compras",
                    "$" to "Ahorro",
                    "▤" to "Estudio",
                    "◆" to "Ejercicio",
                    "⚙" to "Herramientas"
                )

                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 12.dp)
                ) {
                    items(modules) { module ->
                        ModuleCard(
                            symbol = module.first,
                            title = module.second
                        )
                    }
                }

                Text(
                    text = "MATRIX PREMIUM  •  VERSIÓN 1.0.0",
                    color = Color.Gray,
                    fontSize = 10.sp,
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .padding(top = 10.dp)
                )
            }
        }
    }
}

@Composable
fun ModuleCard(
    symbol: String,
    title: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(112.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MatrixCard
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(15.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = symbol,
                color = MatrixGold,
                fontSize = 27.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(9.dp))

            Text(
                text = title,
                color = Color.White,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}
