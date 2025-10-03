package com.example.listacampeones

import android.R.attr.shape
import android.media.Image
import android.os.Bundle
import android.widget.ImageView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.listacampeones.ui.theme.ListaCampeonesTheme
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ListaCampeonesTheme {
                LazyColumn(
                    modifier = Modifier.padding(10.dp, top = 20.dp, end = 10.dp),

                ) {
                    val listaCampeones = iniciarCampeones()
                    item {pintarCartas(listaCampeones) }
                }
            }
        }
    }
}



data class Campeon(
    val nombre: String,
    val titulo: String,
    val lore: String,
    val imagenRes: Int
)

@Composable
fun carta(campeon: Campeon){
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(bottom = 10.dp).border(
            shape = RoundedCornerShape(10.dp),
            width = 2.dp,
            color = colorResource(R.color.grisfuerte)
        )
            .background(
                color = colorResource(R.color.gris),
            )

            )
    {


        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 5.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(campeon.imagenRes),
                contentDescription = "imagen",
                modifier = Modifier.padding(10.dp)
            )
            Text(
                text = campeon.nombre,
                fontSize = 20.sp
            )
            Text(
                text = campeon.titulo
            )
        }
        Text(
            text = campeon.lore,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(10.dp)
        )
    }
}
@Composable
fun pintarCartas(campeones: List<Campeon>){
    campeones.forEach { campeon ->
        carta(campeon)
    }
}
fun iniciarCampeones(): List<Campeon> {
    val campeones = listOf(
        Campeon(
            nombre = "Annie",
            titulo = "La niña que quemó a todo",
            lore = "Annie es una niña con un poder pirotécnico devastador, temida tanto por sus enemigos como por sus aliados.",
            imagenRes = R.drawable.annie,
        ),
        Campeon(
            nombre = "Diana",
            titulo = "La lunática",
            lore = "Diana es una guerrera devota que lucha por el conocimiento perdido de la luna.",
            imagenRes = R.drawable.diana
        ),
        Campeon(
            nombre = "Fizz",
            titulo = "El tiburón",
            lore = "Fizz es un chico travieso que surca los mares buscando diversión, sin preocuparse por nada.",
            imagenRes = R.drawable.fizz
        ),
        Campeon(
            nombre = "Irelia",
            titulo = "La espada de Ionia",
            lore = "Irelia es una guerrera que lucha por proteger su hogar y la belleza de Ionia.",
            imagenRes = R.drawable.irelia
        ),
        Campeon(
            nombre = "Leona",
            titulo = "La luz del sol",
            lore = "Leona es una guerrera que porta la luz del sol para defender a los inocentes.",
            imagenRes = R.drawable.leona
        ),
        Campeon(
            nombre = "Mordekaiser",
            titulo = "El señor del hierro",
            lore = "Mordekaiser es un guerrero espectral que busca conquistar las almas de sus enemigos.",
            imagenRes = R.drawable.mordekaiser
        ),
        Campeon(
            nombre = "Neeko",
            titulo = "La camaleona",
            lore = "Neeko es una extraña pero poderosa criatura que puede cambiar de forma y está llena de energía.",
            imagenRes = R.drawable.neeko
        ),
        Campeon(
            nombre = "Senna",
            titulo = "La luz del expiador",
            lore = "Senna es una tiradora que lucha contra la oscuridad que corrompe el mundo, trayendo luz y esperanza.",
            imagenRes = R.drawable.senna
        ),
        Campeon(
            nombre = "Taric",
            titulo = "El protector de los reinos",
            lore = "Taric es un paladín que se enfrenta a las fuerzas oscuras, defendiendo a aquellos que lo necesitan.",
            imagenRes = R.drawable.taric
        ),
        Campeon(
            nombre = "Teemo",
            titulo = "El explorador scout",
            lore = "Teemo es un pequeño y rápido explorador, temido por su capacidad para sembrar veneno y trampas.",
            imagenRes = R.drawable.teemo
        ),
        Campeon(
            nombre = "Vi",
            titulo = "La justicia con puños",
            lore = "Vi es una luchadora fuerte, conocida por sus puños de hierro y su deseo de hacer justicia.",
            imagenRes = R.drawable.vi
        ),
        Campeon(
            nombre = "Ziggs",
            titulo = "El experto en explosivos",
            lore = "Ziggs es un inventor excéntrico que disfruta haciendo estallar todo a su alrededor.",
            imagenRes = R.drawable.ziggs
        )
    )

    return campeones
}
