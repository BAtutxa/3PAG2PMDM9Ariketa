package com.example.ariketa9

import android.R.attr.onClick
import android.os.Bundle
import android.text.TextUtils.lastIndexOf
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalContentColor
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
    var klik:Int by rememberSaveable() { mutableStateOf(0) }
    val prezioa: Int by rememberSaveable() {mutableStateOf(0) }
    var postre:Postrea = lortuPostrea (postreak, klik)
    Goiburukoa ()
    Body (onClick = {klik++}, postreIrudi = postre.irudia)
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
fun Goiburukoa (){

}
@Composable
fun Body(modifier: Modifier= Modifier, onClick: () -> Unit, postreIrudi:Int){
    Box (
        contentAlignment = Alignment.Center
    ){
        Image(
            painter = painterResource(R.drawable.bakery_back),
            contentDescription = null,
            contentScale = ContentScale.Crop,
        )
        Column() {
            IconButton(
                onClick = onClick
            ) {
                Icon(
                    painter = painterResource(postreIrudi),
                    contentDescription = null,
                    tint = LocalContentColor.current
                )
            }
            Oina ()
        }
    }

}

@Composable
fun Oina(){

}

@Preview(showBackground = true)
@Composable
fun PostreakAPPPreview() {
    Ariketa9Theme {
        PostreakAPP(datuak.postreak)
    }
}