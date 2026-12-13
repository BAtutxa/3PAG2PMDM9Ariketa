package com.example.ariketa9

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ariketa9.datuak.datuak
import com.example.ariketa9.model.Postrea
import com.example.ariketa9.ui.theme.Ariketa9Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Ariketa9Theme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = { Goiburukoa() }
                ) { innerPadding ->
                    PostreakAPP(
                        postreak = datuak.postreak,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun PostreakAPP(postreak: List<Postrea>, modifier: Modifier = Modifier) {
    var klik: Int by rememberSaveable() { mutableStateOf(0) }
    var prezioa: Int by rememberSaveable() { mutableStateOf(0) }

    // Argazkia aukeratu klik-en arabera
    // Agertzen den lehenengo postrea listaren lehena izango da
    var unekoPostrea = postreak[0]
    // Lista irakurri
    for (postrea in postreak) {
        // Nahi ditugun klik lortzerakoan, argazkia aldatu
        if (klik >= postrea.produkzioareHasiera) {
            unekoPostrea = postrea
        }
    }

    //Goiburukoa()
    Body(
        unekoPostrea = unekoPostrea,
        klik = klik,
        prezioa = prezioa,
        onPostreaClick = {
            klik++
            prezioa += unekoPostrea.prezioa
        },
        modifier = modifier
    )
    //Oina()
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Goiburukoa() {
    TopAppBar(
        title = {
            Text(text = "Postreak")
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.DarkGray,
            titleContentColor = Color.White
        )
    )
}

@Composable
fun Body(
    unekoPostrea: Postrea,
    klik: Int,
    prezioa: Int,
    onPostreaClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier.fillMaxSize()) {
        // Fondoa
        Image(
            painter = painterResource(R.drawable.bakery_back),
            contentDescription = "fondoa",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // Postrea
        Image(
            painter = painterResource(unekoPostrea.irudia),
            contentDescription = "postrea",
            modifier = Modifier
                .align(Alignment.Center)
                .size(150.dp)
                .clickable {
                    onPostreaClick()
                }
        )

        Oina(
            klik = klik,
            prezioa = prezioa,
            modifier = Modifier.align(Alignment.BottomCenter)
        )

    }

}

@Composable
fun Oina(klik: Int, prezioa: Int, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.DarkGray)
            .padding(16.dp)
    ) {
        Text(
            text = "Erosketa kopurua: $klik",
            color = Color.White,
        )
        Text(
            text = "Irabazitako dirua $prezioa",
            color = Color.White,
            style = MaterialTheme.typography.titleLarge
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PostreakAPPPreview() {
    Ariketa9Theme {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = { Goiburukoa() }
        ) { innerPadding ->
            PostreakAPP(
                postreak = datuak.postreak,
                modifier = Modifier.padding(innerPadding)
            )
        }

    }
}