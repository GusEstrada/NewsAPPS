package com.example.newsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PantallaNoticias()
        }
    }
}

// Modelo de noticia
data class Noticia(val titulo: String, val fecha: String)

// Lista de noticias
val listaNoticias = listOf(
    Noticia("NASA descubre agua en un exoplaneta a 300 años luz de la Tierra", "01/09/2025"),
    Noticia("Intel presenta su nuevo procesador que supera los 10 GHz", "31/08/2025"),
    Noticia("Japón anuncia el primer tren bala autónomo del mundo", "30/08/2025"),
    Noticia("Estudio revela que los gatos entienden emociones humanas", "29/08/2025"),
    Noticia("Científicos crean plástico biodegradable que desaparece en 3 meses", "28/08/2025"),
    Noticia("Exploradores hallan ciudad perdida bajo la selva amazónica", "27/08/2025")
)

@Composable
fun PantallaNoticias() {
    Column(modifier = Modifier.fillMaxSize()) {

        // Barra superior con buscador
        TextField(
            value = "",
            onValueChange = {},
            placeholder = { Text("Buscar") },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Buscar"
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        )

        // Tabs
        Row(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = "Noticias",
                modifier = Modifier.padding(16.dp)
            )
            Text(
                text = "Eventos",
                color = Color.Gray,
                modifier = Modifier.padding(16.dp)
            )
            Text(
                text = "Clima",
                color = Color.Gray,
                modifier = Modifier.padding(16.dp)
            )
        }

        // Últimas noticias (solo texto, fondo morado)
        Text(
            text = "Últimas noticias",
            modifier = Modifier.padding(8.dp)
        )

        LazyRow(
            modifier = Modifier.padding(8.dp)
        ) {
            items(listaNoticias) { noticia ->
                Box(
                    modifier = Modifier
                        .width(250.dp)
                        .height(80.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFF6A1B9A))
                        .padding(8.dp)
                ) {
                    Text(
                        text = noticia.titulo,
                        color = Color.White,
                        fontSize = 16.sp,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                Spacer(modifier = Modifier.width(16.dp))
            }
        }

        // Alrededor del mundo (tarjetas con "imagen" simulada)
        Text(
            text = "Alrededor del mundo",
            modifier = Modifier.padding(8.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .height(400.dp)
                .padding(8.dp)
        ) {
            items(listaNoticias) { noticia ->
                cardabajo(noticia = noticia)
            }
        }
    }
}

// Tarjeta de noticias para el grid
@Composable
fun cardabajo(noticia: Noticia) {
    Card (
        modifier = Modifier
            .height(200.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(12.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Imagen de fondo
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .background(Color.Gray)
            )

            // Tarjeta para el título
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .height(80.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color.LightGray)
                    .padding(8.dp)
            ) {
                Text(
                    text = noticia.titulo,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 16.sp
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Preview() {
    PantallaNoticias()
}
