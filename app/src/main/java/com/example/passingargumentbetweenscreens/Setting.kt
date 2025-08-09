package com.example.passingargumentbetweenscreens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

// Settings Composable which receives counter as parameter
// passed down as arguments from home screen
@Composable
fun Setting(counter: MutableState<Int>? =null) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Green)
            .padding(10.dp),
        contentAlignment = Alignment.Center
    ) {
        Column {


            // Display the counter
            Text(
                text = "Settings Screen, passed data is ${counter?.value}",
                Modifier.padding(10.dp),
                color = Color.Black
            )
        }
    }
}
