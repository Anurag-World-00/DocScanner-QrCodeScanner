package com.codinghits.docscanner.nav

import kotlinx.serialization.Serializable

sealed class Routes {

    @Serializable
    data object SplashScreenRoute : Routes()

    @Serializable
    data object HomeScreenRoute : Routes()


    @Serializable
    data class QrScreenRoute(
        val uri : String
    ) : Routes()




}