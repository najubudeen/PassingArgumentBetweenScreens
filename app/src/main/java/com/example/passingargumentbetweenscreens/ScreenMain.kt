package com.example.passingargumentbetweenscreens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun ScreenMain() {
    val navController = rememberNavController()
    var dataFromSetting = remember {
        mutableStateOf(0)
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Blue)
    ) {
        Box(
            modifier = Modifier
                .fillMaxHeight(0.9f)
                .background(Color.Blue)
        ) {
            NavHost(navController = navController, startDestination = Routes.Home.route) {
                composable(Routes.Home.route) {
                    Home(navController = navController){
                        dataFromSetting.value = it
                    }
                }
                composable(Routes.Profile.route) {
                    Profile()
                }
                /*composable(Routes.Settings.route + "/{id}") { navBackStack ->
                    val counter = navBackStack.arguments?.getString("id")
        */

            }
        }
        Box(
            modifier = Modifier
                .fillMaxHeight(1f)
                .background(Color.Red)
        ) {
            Setting(dataFromSetting)
        }
    }



}