package com.example.ariketa9

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
                Scaffold( topBar = {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ){
                        Text(text = "Menua", modifier = Modifier.padding(15.dp))
                    }
                }, modifier = Modifier.fillMaxSize()) { innerPadding ->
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
    var postrea = lortuPostrea(postreak, klik)

        Body(onClick = {
            klik++
            prezioa = prezioa + postrea.prezioa

        }, irudia = postrea.irudia, klik = klik, prezioa = prezioa, modifier = modifier)

}

fun lortuPostrea(postreak : List<Postrea>, klik : Int) : Postrea {
    var postrea = postreak[0]
    for(i in postreak){
        if(klik >= i.produkzioareHasiera){
            postrea = i
        }
    }
    return postrea
}
@Composable
fun Body(onClick : () -> Unit, irudia : Int, klik : Int, prezioa : Int, modifier : Modifier = Modifier){
    Box(modifier = modifier.fillMaxSize()){
        var background = painterResource(R.drawable.bakery_back)
        Image(
            painter = background,
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        Image(
            modifier = Modifier.clickable(onClick = onClick).size(150.dp)
                .align(Alignment.Center),
            painter = painterResource(irudia),
            contentDescription = null,
            alignment = Alignment.Center
        )

        Oina(prezioa = prezioa, klik = klik, modifier = Modifier.align(Alignment.BottomCenter) )
    }
}

@Composable
fun Oina(prezioa : Int, klik : Int, modifier: Modifier = Modifier){
    Column(modifier = modifier){
        Text(
            text = "Erosketa kopurua: " + klik
        )
        Text(
            text = "Irabazitako dirua: " + prezioa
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