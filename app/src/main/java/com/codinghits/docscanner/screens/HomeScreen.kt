package com.codinghits.docscanner.screens


import android.Manifest
import android.app.Activity
import android.content.pm.PackageManager
import android.util.Log
import android.widget.Toast
import androidx.activity.compose.LocalActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.codinghits.docscanner.R
import com.codinghits.docscanner.model.PdfModel
import com.codinghits.docscanner.nav.Routes
import com.codinghits.docscanner.utils.copyPdfFileToAppDirectory
import com.codinghits.docscanner.viewModel.MyViewModel
import com.google.mlkit.vision.documentscanner.GmsDocumentScannerOptions
import com.google.mlkit.vision.documentscanner.GmsDocumentScanning
import com.google.mlkit.vision.documentscanner.GmsDocumentScanningResult
import com.journeyapps.barcodescanner.ScanContract
import com.journeyapps.barcodescanner.ScanOptions
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

val fontFamily = FontFamily(
    Font(R.font.adlam_display)

)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(viewModel: MyViewModel = hiltViewModel() , navController: NavController) {


    val context = LocalContext.current


    var scanResult by remember { mutableStateOf("") }

    val barcodeLauncher = rememberLauncherForActivityResult(ScanContract()) { result ->
        if (result.contents.isNullOrEmpty()) {
            // Handle cancel
            scanResult = ""
        } else {
            scanResult = result.contents
            navController.navigate(Routes.QrScreenRoute(uri = result.contents))

        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            barcodeLauncher.launch(
                ScanOptions().apply {
                    setDesiredBarcodeFormats(ScanOptions.ALL_CODE_TYPES)
                    setPrompt("Scan QR")
                    setCameraId(0)
                    setBeepEnabled(true)
                    setOrientationLocked(false)
                }
            )
        } else {
            // Permission denied - you can show a message here if needed
        }
    }

    // Barcode scanner launcher


    fun checkCameraPermissionAndScan() {
        when (PackageManager.PERMISSION_GRANTED) {
            ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) -> {
                // Permission already granted
                barcodeLauncher.launch(
                    ScanOptions().apply {
                        setDesiredBarcodeFormats(ScanOptions.ALL_CODE_TYPES)
                        setPrompt("Scan QR")
                        setCameraId(0)
                        setBeepEnabled(true)
                        setOrientationLocked(false)
                    }
                )
            }

            else -> {
                // Request permission
                permissionLauncher.launch(Manifest.permission.CAMERA)
            }
        }
    }


    val state = viewModel.getAllPdfState.collectAsStateWithLifecycle()

    val activity = LocalActivity.current as Activity

    val scannerLauncher =
        rememberLauncherForActivityResult(contract = ActivityResultContracts.StartIntentSenderForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                val scannerResult = GmsDocumentScanningResult.fromActivityResultIntent(result.data)
                scannerResult?.pdf?.let { pdf ->
                    Log.d("pdf", pdf.uri.lastPathSegment.toString())
                    val date = Date()
                    val fileName = SimpleDateFormat(
                        "dd-MMM-yyyy HH:mm:ss",
                        Locale.getDefault()
                    ).format(date) + ".pdf"


                    copyPdfFileToAppDirectory(context, pdf.uri, fileName)


                    val pdfEntity = PdfModel(

                        id = UUID.randomUUID().toString(),
                        name = fileName,
                        size = "10 Kb",
                        lastModifiedTime = date.toString()


                    )

                    viewModel.insertPdf(pdfEntity)


                }
            }
        }

    val scanner = remember {
        GmsDocumentScanning.getClient(
            GmsDocumentScannerOptions.Builder().setGalleryImportAllowed(true).setResultFormats(
                GmsDocumentScannerOptions.RESULT_FORMAT_PDF
            ).setScannerMode(
                GmsDocumentScannerOptions.SCANNER_MODE_FULL
            ).build()
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Doc Scanner",
                        color = Color.White,
                        fontFamily = fontFamily,
                        fontSize = 22.sp
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black
                ),
                 actions = {
                    IconButton(onClick = {
                        checkCameraPermissionAndScan()
                    }) {
                        Icon(
                            Icons.Default.QrCodeScanner, contentDescription = null,
                            tint = Color.White
                        )
                    }

                }

            )

        },


        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = {
                    scanner.getStartScanIntent(activity).addOnSuccessListener {
                        scannerLauncher.launch(
                            IntentSenderRequest.Builder(it).build()
                        )

                    }.addOnFailureListener {
                        Toast.makeText(context, it.message.toString(), Toast.LENGTH_SHORT).show()
                    }
                },

                icon = { Icon(Icons.Default.CameraAlt, contentDescription = "Scan") },
                text = { Text("Scan") },
                containerColor = Color(0xFF03DAC5),
            )
        },
        floatingActionButtonPosition = FabPosition.End
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
                .padding(paddingValues),
            contentAlignment = Alignment.TopStart
        ) {
            when {
                state.value.loading -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }

                state.value.error.isNotEmpty() -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(state.value.error.toString())
                    }
                }

                state.value.data.isNotEmpty() -> {

                    LazyColumn {
                        items(state.value.data, key = { pdfKey ->
                            pdfKey.id
                        }) { pdfEntity ->
                            PdfLayout(
                                fileName = pdfEntity.name.toString(),
                                fileSize = pdfEntity.size.toString(),
                                fileDate = pdfEntity.lastModifiedTime.toString(),
                                pdfEntity = pdfEntity
                            )


                        }
                    }
                }

            }

        }

    }
}

