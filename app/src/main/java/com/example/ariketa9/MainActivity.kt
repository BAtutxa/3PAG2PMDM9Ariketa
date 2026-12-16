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
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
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
                // Aplikazio nagusiari datuak objetuko postreen zerrenda pasatzen zaio
                PostreakAPP(postreak = datuak.postreak)
            }
        }
    }
}

/**
 * Egindako salmenten (kliken) arabera zein postre erakutsi behar den kalkulatzen du.
 */
fun erakutsiBeharrekoPostrea(
    postreak: List<Postrea>,
    saldutakoKopurua: Int
): Postrea {
    var unekoPostrea = postreak.first()
    for (postrea in postreak) {
        if (saldutakoKopurua >= postrea.produkzioarenHasiera) {
            unekoPostrea = postrea
        } else {
            // Zerrenda produkzioareHasiera balioaren arabera ordenatuta dagoenez, buklea gelditzen da
            break
        }
    }
    return unekoPostrea
}

@Composable
fun PostreakAPP(
    postreak: List<Postrea>,
    modifier: Modifier = Modifier
) {
    // rememberSaveable erabiltzen da orientazio aldaketetan edo 2. planoan egoera ez galtzeko
    var klik by rememberSaveable { mutableStateOf(0) }
    var irabazitakoDirua by rememberSaveable { mutableStateOf(0) }

    // Uneko klik kopuruaren arabera dagokion postrea lortzen da
    val unekoPostrea = erakutsiBeharrekoPostrea(
        postreak = postreak,
        saldutakoKopurua = klik
    )

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            Goiburukoa()
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Gorputzak eskuragarri dagoen espazio guztia hartzen du (weight = 1f)
            Body(
                postreIrudia = unekoPostrea.irudia,
                onPostreaKlik = {
                    // Uneko postrearen prezioa gehitzen da eta klik kopurua handitzen da
                    irabazitakoDirua += unekoPostrea.prezioa
                    klik++
                },
                modifier = Modifier.weight(1f)
            )

            // Behealdean erosketa kopurua eta irabazitako dirua erakusten dira
            Oina(
                klikKopurua = klik,
                irabazitakoDirua = irabazitakoDirua
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Goiburukoa(modifier: Modifier = Modifier) {
    TopAppBar(
        title = {
            Text(
                text = "Postreak",
                color = Color.White,
                fontWeight = FontWeight.Medium
            )
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color(0xFF008577)
        ),
        modifier = modifier
    )
}

@Composable
fun Body(
    postreIrudia: Int,
    onPostreaKlik: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize()
    ) {
        // Fondo irudia (egiaztatu res/drawable karpetan irudiaren izena 'bakery_back' dela)
        Image(
            painter = painterResource(id = R.drawable.bakery_back),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // Gainean postrearen irudia, klik egiteko aukerarekin
        Image(
            painter = painterResource(id = postreIrudia),
            contentDescription = "Postrea",
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .width(150.dp)
                .height(150.dp)
                .align(Alignment.Center)
                .clickable { onPostreaKlik() }
        )
    }
}

@Composable
fun Oina(
    klikKopurua: Int,
    irabazitakoDirua: Int,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(16.dp)
    ) {
        // Erosketa kopuruaren errenkada
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Erosketa kopurua:",
                fontSize = 20.sp,
                color = Color.DarkGray
            )
            Text(
                text = klikKopurua.toString(),
                fontSize = 20.sp,
                color = Color.DarkGray
            )
        }

        // Irabazitako diruaren errenkada
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Irabazitako dirua:",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF008577)
            )
            Text(
                text = irabazitakoDirua.toString(),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF008577)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PostreakAPPPreview() {
    Ariketa9Theme {
        PostreakAPP(datuak.postreak)
    }
}