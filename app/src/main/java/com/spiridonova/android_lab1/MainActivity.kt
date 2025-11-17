package com.spiridonova.android_lab1

import android.os.Bundle
import android.os.PersistableBundle
import android.text.style.BackgroundColorSpan
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Text(
                modifier = Modifier
                    .background(color = Color.Red)
                    .padding(start = 30.dp , top =16.dp ,
                        end = 25.dp , bottom = 32.dp )
                    .width(60.dp)
                    .border(width = 10.dp,
                        color = Color.Blue),

                text = "Hello Diana!",
                fontWeight = FontWeight.Bold,
                color = Color.Blue,
                fontFamily = FontFamily.Cursive,
                fontSize = 40.sp)


        }
        println("Hello word!")
    }
}