package com.example.ariketa9

import android.R.attr.onClick
import android.os.Bundle
import android.text.TextUtils.lastIndexOf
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
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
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
                    topBar = {
                        Row( modifier = Modifier.fillMaxWidth()
                            .background(MaterialTheme.colorScheme.onBackground),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            modifier = Modifier.padding(15.dp),
                            text = "Postreak",
                            color = MaterialTheme.colorScheme.onPrimary,
                            style = MaterialTheme.typography.titleLarge
                        )
                    }},
                    modifier = Modifier.fillMaxSize()) { innerPadding ->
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
    var klik:Int by rememberSaveable() { mutableStateOf(0) }
    var prezioa: Int by rememberSaveable() {mutableStateOf(0) }
    var postre:Postrea = lortuPostrea (postreak, klik)
    Body (onClick = {
        klik++
        prezioa = prezioa + postre.prezioa
    }, postreIrudi = postre.irudia, prezioa = prezioa, klik = klik)
}

fun lortuPostrea (postreak: List<Postrea>, klik:Int): Postrea{
    if (klik<postreak[postreak.lastIndex].produkzioareHasiera)
        for ((index,postre) in postreak.withIndex()){
            if (postreak[index+1].produkzioareHasiera>klik){
                return postre
            }
        }
    return postreak[0]
}

@Composable
fun Body(modifier: Modifier= Modifier, onClick: () -> Unit, postreIrudi:Int, prezioa:Int, klik:Int){
    Box ( modifier = Modifier.fillMaxSize()
    ){
        Image(
            painter = painterResource(R.drawable.bakery_back),
            contentDescription = null,
            contentScale = ContentScale.Crop,

        )
        Image(
            modifier = Modifier.clickable(onClick = onClick)
                .size(250.dp)
                .align(Alignment.Center),
            painter = painterResource(postreIrudi),
            contentDescription = null,
            alignment = Alignment.Center

        )
        Oina (modifier = Modifier
            .align(Alignment.BottomCenter)
            .fillMaxWidth(),prezioa=prezioa, klik = klik)

    }

}

@Composable
fun Oina(modifier: Modifier=Modifier,prezioa:Int, klik:Int){
    Column(modifier = modifier.background(MaterialTheme.colorScheme.onBackground)) {
        Text(
            text = "Erosketa kopurua: $klik",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onPrimary
        )
        Text(
            text = "Irabazitako dirua: $prezioa",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onPrimary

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