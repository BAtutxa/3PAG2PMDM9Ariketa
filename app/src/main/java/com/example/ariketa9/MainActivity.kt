package com.example.ariketa9

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
                    postreak = datuak.postreak,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}

@Composable
fun PostreakAPP(
    postreak: List<Postrea>,
    modifier: Modifier = Modifier
) {
    var klik by rememberSaveable { mutableIntStateOf(0) }
    var irabazitakoDirua by rememberSaveable { mutableIntStateOf(0) }

    val unekoPostrea = postreak.lastOrNull { klik >= it.produkzioareHasiera }
        ?: postreak.first()

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            Goiburukoa(title = "Postreak")
        }
    ) { innerPadding ->
        Body(
            postrea = unekoPostrea,
            klik = klik,
            irabazitakoDirua = irabazitakoDirua,
            onPostreaClick = {
                klik++
                irabazitakoDirua += unekoPostrea.prezioa
            },
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@Composable
fun Goiburukoa(
    title: String,
    modifier: Modifier = Modifier
) {
    Surface(
        color = MaterialTheme.colorScheme.primaryContainer,
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                style = MaterialTheme.typography.titleLarge
            )
        }
    }
}

@Composable
fun Body(
    postrea: Postrea,
    klik: Int,
    irabazitakoDirua: Int,
    onPostreaClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize()
    ) {
        Image(
            painter = painterResource(id = R.drawable.bakery_back),
            contentDescription = "Today's special",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 72.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = postrea.irudia),
                contentDescription = null,
                modifier = Modifier
                    .size(160.dp)
                    .clickable { onPostreaClick() }
            )
        }

        Oina(
            klik = klik,
            irabazitakoDirua = irabazitakoDirua,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
        )
    }
}

@Composable
fun Oina(
    klik: Int,
    irabazitakoDirua: Int,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .background(Color(0xCC22282A))
            .padding(horizontal = 16.dp, vertical = 10.dp)
    ) {
        Text(
            text = "Klikatutako kopurua: $klik",
            color = Color.White,
            style = MaterialTheme.typography.bodyMedium
        )
        Text(
            text = "Irabazitako dirua: $irabazitakoDirua",
            color = Color.White,
            style = MaterialTheme.typography.titleMedium
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PostreakAPPPreview() {
    Ariketa9Theme {
        PostreakAPP(postreak = datuak.postreak)
    }
}