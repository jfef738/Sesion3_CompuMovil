package com.example.sesion3_compumovil

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.TextField
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HelloWorld()
        }
    }
}

@Composable
fun HelloWorld() {
    var counter by remember{ mutableStateOf(0) }
    var text by remember {mutableStateOf(" ") }
    var message by remember { mutableStateOf(" ") }
    val context = LocalContext.current
    Column(modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(30.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally)
    {
        Text(text = "Hello", color = colorResource(id = R.color.my_color), fontSize = 25.sp)
        Text(text = "World", color = colorResource(id = R.color.my_color), fontSize = 25.sp)
        TextField(
            value = text,
            onValueChange = {text = it},
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                Log.i( "TAG", "The button has been clicked")
                Toast.makeText(context, "the button has been clicked", Toast.LENGTH_LONG)
                counter++
                message = text
            }, modifier = Modifier.fillMaxWidth()) {
            Text(text="Click Me!")
        }
        Text( text = "counter: $counter")
        Text( text = "Word: $message")
    }
}