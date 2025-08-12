package com.codinghits.docscanner.screens
import com.codinghits.docscanner.R

import android.util.Log
import android.util.Patterns
import android.widget.Toast
import androidx.activity.result.IntentSenderRequest
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.KeyboardBackspace
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FabPosition
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QrScreen(uri: String , navController: NavController) {
    val uriHandler = LocalUriHandler.current
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Qr Screen",
                        color = Color.White,
                        fontFamily = fontFamily,
                        fontSize = 22.sp
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black
                ),
                navigationIcon = {
                    Icon(Icons.Default.KeyboardBackspace ,  contentDescription = null , tint = Color.White,

                        modifier = Modifier.clickable{
                            navController.popBackStack()
                        }
                        )
                }


            )

        },


    ){padd ->
        Column (modifier = Modifier.fillMaxSize().background(Color.Black).padding(padd).padding( bottom = 50.dp).padding(horizontal = 10.dp) ,

            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally

        ){


            Image(painterResource(R.drawable.qr) , contentDescription = null , modifier = Modifier.size(300.dp))

            Spacer(Modifier.height(10.dp))
            Text(text = uri.toString() , color = Color.White , maxLines = 5)

            Spacer(Modifier.height(10.dp))

            if( Patterns.WEB_URL.matcher(uri).matches()){
                Button(onClick = {
                    uriHandler.openUri(uri)
                } , shape = RoundedCornerShape(15.dp),colors = ButtonDefaults.buttonColors(


                    containerColor = Color(0xFF2C2C2C),

                    ), elevation = ButtonDefaults.buttonElevation(3.dp),
                    modifier = Modifier.fillMaxWidth().height(50.dp)) {

                    Text("Go to website", color = Color.White)


                }
            }








        }
    }




}