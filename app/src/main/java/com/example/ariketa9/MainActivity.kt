package com.example.ariketa9

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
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
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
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

    var klik by rememberSaveable { mutableIntStateOf(0) }
    var dirua by rememberSaveable { mutableIntStateOf(0) }
    var indizea by rememberSaveable { mutableIntStateOf(0) }
    var produkHasiera by rememberSaveable { mutableIntStateOf(5) }

    Scaffold(
        topBar = {
            Goiburukoa()
        }
    ) { paddingValues ->

        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {

            Body(
                postreak = postreak,
                indizea = indizea,
                onSalmenta = {
                    klik++
                    dirua += postreak[indizea].prezioa

                    if (klik == produkHasiera) {
                        produkHasiera = postreak[indizea + 2].produkzioareHasiera
                        indizea++
                    }
                },
            )

            Oina(klik, dirua)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Goiburukoa() {

    TopAppBar(
        title = {
            Text(text = "PostreakAPP")
        }
    )
}

@Composable
fun Body(
    postreak: List<Postrea>,
    indizea: Int,
    onSalmenta: () -> Unit,
    modifier: Modifier = Modifier
) {

    Box(
        modifier = modifier
            .size(650.dp)
    ) {

        Image(
            painter = painterResource(R.drawable.bakery_back),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Image(
            painter = painterResource(postreak[indizea].irudia),
            contentDescription = "Postrea",
            modifier = Modifier
                .align(Alignment.Center)
                .clickable {
                    onSalmenta()
                }
        )
    }
}

@Composable
fun Oina(klik: Int, dirua: Int) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(text = "Salmentak: $klik")

        Text(text = "Irabazitako dirua: $dirua €")
    }
}

@Preview(showBackground = true)
@Composable
fun PostreakAPPPreview() {
    Ariketa9Theme {
        PostreakAPP(datuak.postreak)
    }
}