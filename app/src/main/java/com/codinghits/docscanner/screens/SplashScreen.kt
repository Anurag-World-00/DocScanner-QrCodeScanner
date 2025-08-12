package com.codinghits.docscanner.screens
import com.codinghits.docscanner.R

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.codinghits.docscanner.nav.Routes
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavController) {


    Box(modifier = Modifier.fillMaxSize().background(Color.Black) , contentAlignment = Alignment.Center ){

        LaunchedEffect(Unit) {

            delay(2000)
            navController.navigate(Routes.HomeScreenRoute){
                popUpTo(Routes.SplashScreenRoute){
                    inclusive = true
                }
            }

        }



            Image(painter = painterResource(R.drawable.pdf) , contentDescription = null , modifier = Modifier.size(100.dp))


    }
    
}