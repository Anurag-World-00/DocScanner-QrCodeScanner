package com.codinghits.docscanner.nav

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.codinghits.docscanner.screens.HomeScreen
import com.codinghits.docscanner.screens.QrScreen
import com.codinghits.docscanner.screens.SplashScreen

@Composable
fun Navigation() {

    val navController = rememberNavController()

    NavHost(navController , startDestination = Routes.SplashScreenRoute){


        composable <Routes.SplashScreenRoute>{
            SplashScreen(navController)
        }


        composable <Routes.QrScreenRoute>{
            val data = it.toRoute<Routes.QrScreenRoute>()
            QrScreen(
                uri = data.uri
,navController
            )
        }


        composable <Routes.HomeScreenRoute>{
            HomeScreen(navController = navController)
        }



    }

}