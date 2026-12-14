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
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ariketa9.datuak.datuak
import com.example.ariketa9.model.Postrea
import com.example.ariketa9.ui.theme.Ariketa9Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Ariketa9Theme {
                PostreakAPP(
                    postreak = datuak.postreak
                )
            }
        }
    }
}

@Composable
fun PostreakAPP(postreak: List<Postrea>, modifier: Modifier = Modifier) {
    var klik by rememberSaveable { mutableIntStateOf(0) }
    var dirua by rememberSaveable { mutableIntStateOf(0) }

    val postrea = postreaAukeratu(postreak, klik)

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = { Goiburukoa() }
    ) { innerPadding ->
        Body(
            postrea = postrea,
            klik = klik,
            dirua = dirua,
            onClick = {
                dirua += postrea.prezioa
                klik++
            },
            modifier = Modifier.padding(innerPadding)
        )
    }
}

fun postreaAukeratu(postreak: List<Postrea>, klik: Int): Postrea {
    var unekoPostrea = postreak.first()
    for (postrea in postreak) {
        if (klik >= postrea.produkzioareHasiera) {
            unekoPostrea = postrea
        } else {
            break
        }
    }
    return unekoPostrea
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Goiburukoa() {
    TopAppBar(
        title = {
            Text(text = "Postreak")
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color(0xFF333333),
            titleContentColor = Color.White
        )
    )
}

@Composable
fun Body(
    postrea: Postrea,
    klik: Int,
    dirua: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize()
    ) {
        Image(
            painter = painterResource(id = R.drawable.bakery_back),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Image(
            painter = painterResource(id = postrea.irudia),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .size(150.dp)
                .align(Alignment.Center)
                .clickable { onClick() }
        )
        Oina(
            klik = klik,
            dirua = dirua,
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}

@Composable
fun Oina(
    klik: Int,
    dirua: Int,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(Color(0xFF333333))
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Text(
            text = "Erosketa kopurua: $klik",
            color = Color.White,
            fontSize = 14.sp
        )
        Text(
            text = "Irabazitako dirua: $dirua",
            color = Color.White,
            fontSize = 22.sp
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PostreakAPPPreview() {
    Ariketa9Theme {
        PostreakAPP(datuak.postreak)
    }
}