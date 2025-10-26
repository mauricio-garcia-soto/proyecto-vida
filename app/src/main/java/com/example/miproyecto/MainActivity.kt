 package com.example.miproyecto

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import com.example.miproyecto.ui.theme.MiProyectoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MiProyectoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                   CrecimientoApp(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}
 @Composable
 fun CrecimientoApp(modifier: Modifier=Modifier){
    var click by remember { mutableStateOf(0) }
    var edad by remember { mutableStateOf(0) }
     val img= when (edad){
        0->R.drawable.humano0
         1->R.drawable.humano1
         2->R.drawable.humano2
         3->R.drawable.humano3
         4->R.drawable.humano4
         5->R.drawable.humano5
         else -> R.drawable.humano6
     }
     Column(modifier = Modifier.fillMaxSize(),
         horizontalAlignment = Alignment.CenterHorizontally,
         verticalArrangement = Arrangement.Center){
         Image(
             painter = painterResource(img),
             contentDescription = null


         )
         Button(onClick = {
             edad= if (edad>6){
                 0
             }else edad+1;
         }
         ) { Text("siguiente etapa") }
     }
 }
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "ciclo de la vida",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MiProyectoTheme {
        CrecimientoApp()
    }
}