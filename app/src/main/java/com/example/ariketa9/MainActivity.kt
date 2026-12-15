package com.example.ariketa9

import android.annotation.SuppressLint
import android.graphics.Paint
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
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
                    topBar = {Goiburukoa()}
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

@SuppressLint("AutoboxingStateCreation")
@Composable
fun PostreakAPP(postreak: List<Postrea>, modifier: Modifier = Modifier) {
    var klik:Int by rememberSaveable() { mutableStateOf(0) }
    var prezioa: Int by rememberSaveable() {mutableStateOf(0) }

    var postrea = postreak[0]
    for (uPostrea in postreak) {
        if (klik >= postrea.produkzioareHasiera) {
            postrea = uPostrea
        }
    }


    //Goiburukoa()
    Body(
        postrea = postrea,
        klik = klik,
        prezioa = prezioa,
        onPostreaClick = {
            klik++
            prezioa += postrea.prezioa
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Goiburukoa (){
    TopAppBar(
        title = {
            Text(text="Postreak")
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.onBackground,
            titleContentColor = MaterialTheme.colorScheme.onPrimary
        )
    )
}

@Composable
fun Body(
    postrea: Postrea,
    klik: Int,
    prezioa: Int,
    onPostreaClick: () -> Unit
){
    Box(modifier=Modifier.fillMaxSize()) {
        Image(
            painterResource(R.drawable.bakery_back),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Image(
            painter = painterResource(postrea.irudia),
            contentDescription = null,
            modifier = Modifier
                .align(Alignment.Center)
                .size(150.dp)
                .clickable() {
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
fun Oina(
    klik: Int,
    prezioa: Int,
    modifier: Modifier = Modifier
){
    Column(
        modifier=modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.onBackground)
            .padding(16.dp)
    ){
        Text(
            text="Erosketa kopurua: $klik",
            color = MaterialTheme.colorScheme.onPrimary
        )

        Text(
            text="Irabazitako dirua: $prezioa",
            color = MaterialTheme.colorScheme.onPrimary,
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