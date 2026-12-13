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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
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
                Scaffold(
                    modifier = Modifier.fillMaxSize(), topBar = { Goiburukoa() }) { innerPadding ->
                    PostreakAPP(
                        postreak = datuak.postreak, modifier = Modifier.padding(innerPadding)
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

    val unekoPostrea = postreak.lastOrNull { klik >= it.produkzioareHasiera } ?: postreak.first()

    Column(
        modifier = modifier.fillMaxSize()
    ) {
        Body(
            postre = unekoPostrea, onPostreaClick = {
                prezioa += unekoPostrea.prezioa
                klik++
            }, modifier = Modifier.weight(1f)
        )
        Oina(
            erosketaKopurua = klik, irabazitakoDirua = prezioa
        )
    }

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Goiburukoa() {
    TopAppBar(
        title = {
            Text(
                text = "Postreak", color = Color.White
            )
        }, colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color(0xFF2B2D30)
        )
    )
}

@Composable
fun Body(
    postre: Postrea, onPostreaClick: () -> Unit, modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(R.drawable.bakery_back),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Image(
            painter = painterResource(postre.irudia),
            contentDescription = null,
            modifier = Modifier
                .size(150.dp)
                .clickable { onPostreaClick() })
    }
}

@Composable
fun Oina(
    erosketaKopurua: Int, irabazitakoDirua: Int, modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(Color(0xFF2B2D30))
            .padding(16.dp)
    ) {
        Text(
            text = "Erosketa kopurua: $erosketaKopurua", color = Color.White, fontSize = 16.sp
        )
        Text(
            text = "Irabazitako dirua: $irabazitakoDirua",
            color = Color.White,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PostreakAPPPreview() {
    Ariketa9Theme {
        Scaffold(
            modifier = Modifier.fillMaxSize(), topBar = { Goiburukoa() }) { innerPadding ->
            PostreakAPP(
                postreak = datuak.postreak, modifier = Modifier.padding(innerPadding)
            )
        }
    }
}