
package com.matrix.premium

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF090812)
private val Purple = Color(0xFF9B72FF)
private val Gold = Color(0xFFD6B56D)
private val CardColor = Color(0xFF191525)
private val Muted = Color(0xFFAAA4B8)

data class MatrixModule(
    val symbol: String,
    val name: String,
    val description: String
)

private val modules = listOf(
    MatrixModule("✓", "Tareas", "Organiza tus actividades y pendientes."),
    MatrixModule("✎", "Notas", "Guarda tus ideas y apuntes."),
    MatrixModule("▦", "Calendario", "Organiza tus fechas y eventos."),
    MatrixModule("◷", "Temporizador", "Controla tu tiempo."),
    MatrixModule("★", "Hábitos y metas", "Construye buenos hábitos."),
    MatrixModule("🛒", "Compras", "Organiza tus listas de compras."),
    MatrixModule("$", "Ahorro", "Controla tus objetivos de ahorro."),
    MatrixModule("▤", "Estudio", "Organiza tus sesiones de estudio."),
    MatrixModule("◆", "Ejercicio", "Registra tu actividad física."),
    MatrixModule("⚙", "Herramientas", "Accede a tus herramientas.")
)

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
    var selectedModule by remember {
        mutableStateOf<MatrixModule?>(null)
    }

    var selectedTab by remember {
        mutableStateOf("Inicio")
    }

    BackHandler(enabled = selectedModule != null) {
        selectedModule = null
    }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Purple,
            secondary = Gold,
            background = Background,
            surface = CardColor
        )
    ) {
        Scaffold(
            containerColor = Background,
            bottomBar = {
                MatrixNavigationBar(
                    selected = selectedTab,
                    onSelect = {
                        selectedTab = it
                        selectedModule = null
                    }
                )
            }
        ) { padding ->

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .background(
                        Brush.verticalGradient(
                            listOf(
                                Color(0xFF21143B),
                                Background
                            )
                        )
                    )
            ) {
                when {
                    selectedModule != null -> {
                        ModuleScreen(
                            module = selectedModule!!,
                            onBack = {
                                selectedModule = null
                            }
                        )
                    }

                    selectedTab == "Inicio" -> {
                        HomeScreen(
                            onModuleClick = {
                                selectedModule = it
                            }
                        )
                    }

                    selectedTab == "Estadísticas" -> {
                        SimpleScreen(
                            title = "Estadísticas",
                            description = "Aquí podrás consultar tu progreso y tus resultados."
                        )
                    }

                    selectedTab == "Ajustes" -> {
                        SimpleScreen(
                            title = "Ajustes",
                            description = "Personalización, seguridad, copias de seguridad y actualizaciones."
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun HomeScreen(
    onModuleClick: (MatrixModule) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            start = 20.dp,
            end = 20.dp,
            top = 20.dp,
            bottom = 24.dp
        ),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .background(
                            Brush.linearGradient(
                                listOf(Gold, Purple)
                            ),
                            RoundedCornerShape(17.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "M",
                        color = Background,
                        fontSize = 34.sp,
                        fontWeight = FontWeight.Black
                    )
                }

                Spacer(Modifier.width(13.dp))

                Column {
                    Text(
                        "MATRIX",
                        color = Color.White,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 4.sp
                    )
                    Text(
                        "P R E M I U M",
                        color = Gold,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 3.sp
                    )
                }

                Spacer(Modifier.weight(1f))

                Text(
                    "✦",
                    color = Gold,
                    fontSize = 27.sp
                )
            }
        }

        item {
            Column {
                Text(
                    "TU ESPACIO PERSONAL",
                    color = Gold,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                )

                Spacer(Modifier.height(7.dp))

                Text(
                    "Organiza tu mundo.",
                    color = Color.White,
                    fontSize = 27.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    "Domina tu tiempo.",
                    color = Muted,
                    fontSize = 17.sp
                )
            }
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(
                    containerColor = CardColor
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            "BIENVENIDO A MATRIX",
                            color = Gold,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(Modifier.height(8.dp))

                        Text(
                            "Todo lo importante,\nen un solo lugar.",
                            color = Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    Text(
                        "♛",
                        color = Gold,
                        fontSize = 43.sp
                    )
                }
            }
        }

        item {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "MIS HERRAMIENTAS",
                    color = Gold,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                )

                Spacer(Modifier.weight(1f))

                Text(
                    "10 módulos",
                    color = Muted,
                    fontSize = 11.sp
                )
            }
        }

        item {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(590.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                userScrollEnabled = false
            ) {
                items(modules) { module ->
                    ModuleCard(
                        module = module,
                        onClick = {
                            onModuleClick(module)
                        }
                    )
                }
            }
        }

        item {
            Text(
                "MATRIX PREMIUM  •  VERSIÓN 1.0.0",
                color = Muted,
                fontSize = 10.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        }
    }
}

@Composable
fun ModuleCard(
    module: MatrixModule,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(135.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(19.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardColor
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(15.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                module.symbol,
                color = Gold,
                fontSize = 27.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(8.dp))

            Text(
                module.name,
                color = Color.White,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                "Abrir módulo  →",
                color = Purple,
                fontSize = 10.sp
            )
        }
    }
}

@Composable
fun ModuleScreen(
    module: MatrixModule,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(22.dp)
    ) {
        Text(
            "← VOLVER",
            color = Gold,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.clickable {
                onBack()
            }
        )

        Spacer(Modifier.height(45.dp))

        Text(
            module.symbol,
            color = Gold,
            fontSize = 55.sp
        )

        Spacer(Modifier.height(15.dp))

        Text(
            module.name,
            color = Color.White,
            fontSize = 29.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(12.dp))

        Text(
            module.description,
            color = Muted,
            fontSize = 15.sp
        )

        Spacer(Modifier.height(30.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = CardColor
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                Text(
                    "MÓDULO MATRIX",
                    color = Gold,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(10.dp))

                Text(
                    "Estamos preparando este espacio para incorporar todas sus funciones.",
                    color = Color.White,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
fun SimpleScreen(
    title: String,
    description: String
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Text(
            "MATRIX PREMIUM",
            color = Gold,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 2.sp
        )

        Spacer(Modifier.height(30.dp))

        Text(
            title,
            color = Color.White,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(12.dp))

        Text(
            description,
            color = Muted,
            fontSize = 15.sp
        )
    }
}

@Composable
fun MatrixNavigationBar(
    selected: String,
    onSelect: (String) -> Unit
) {
    NavigationBar(
        containerColor = Color(0xFF100D19),
        contentColor = Gold
    ) {
        val destinations = listOf(
            "Inicio" to "⌂",
            "Estadísticas" to "▥",
            "Ajustes" to "⚙"
        )

        destinations.forEach { destination ->
            NavigationBarItem(
                selected = selected == destination.first,
                onClick = {
                    onSelect(destination.first)
                },
                icon = {
                    Text(
                        destination.second,
                        fontSize = 20.sp
                    )
                },
                label = {
                    Text(
                        destination.first,
                        fontSize = 10.sp
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Gold,
                    selectedTextColor = Gold,
                    indicatorColor = Color(0xFF302344),
                    unselectedIconColor = Muted,
                    unselectedTextColor = Muted
                )
            )
        }
    }
}
