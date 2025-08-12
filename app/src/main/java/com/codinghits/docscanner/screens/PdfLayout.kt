package com.codinghits.docscanner.screens

import android.app.Activity
import android.content.Intent
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DeleteForever
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.codinghits.docscanner.R
import com.codinghits.docscanner.model.PdfModel
import com.codinghits.docscanner.utils.getFileUri
import com.codinghits.docscanner.utils.renameFile
import com.codinghits.docscanner.utils.sharePdf
import com.codinghits.docscanner.viewModel.MyViewModel
import java.util.Date

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun PdfLayout(
    fileName: String,
    fileSize: String,
    fileDate: String,
    pdfEntity: PdfModel,

    viewModel: MyViewModel = hiltViewModel()

) {


    val showDeleteDialog = remember { mutableStateOf(false) }
    val showUpdateDialog = remember { mutableStateOf(false) }
    val context = LocalContext.current
    val activity = LocalContext.current as Activity
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF2C2C2C)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp), // consistent elevation
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight() // fixed height for uniform look
            .padding(horizontal = 8.dp, vertical = 4.dp)
            .combinedClickable(
                onClick = {
                    val getFileUri = getFileUri(context, fileName)
                    val browserIntent = Intent(Intent.ACTION_VIEW, getFileUri)
                    browserIntent.flags = Intent.FLAG_GRANT_READ_URI_PERMISSION
                    activity.startActivity(browserIntent)
                },
                onLongClick = {
                    showDeleteDialog.value = true
                }
            )
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_pdf),
                contentDescription = "PDF Icon",
                tint = Color.White,
                modifier = Modifier.size(90.dp)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = fileName,
                    fontFamily = fontFamily,
                    fontSize = 20.sp,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = Color.White,
                        fontWeight = FontWeight.Medium
                    ),
                    maxLines = 1
                )
                Text(
                    text = fileSize,
                    style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFFAAAAAA))
                )
                Text(
                    text = "Date: $fileDate",
                    style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFFAAAAAA))
                )
            }

            IconButton(onClick = {

                if (showUpdateDialog.value == false) {
                    showUpdateDialog.value = true
                } else {
                    showUpdateDialog.value = false
                }

            }




            ) {
                Icon(
                    imageVector = Icons.Default.MoreVert,
                    contentDescription = "More Options",
                    tint = Color.White
                )
            }
            IconButton(onClick = {
                val pdfUri = getFileUri(context, fileName)
                sharePdf(context, pdfUri)
            }) {
                Icon(
                    imageVector = Icons.Default.Share,
                    contentDescription = "Share PDF",
                    tint = Color.White
                )
            }
        }
    }

    BlackActionDialog(
        showDialog = showDeleteDialog,
        actionType = DialogActionType.DELETE,
        onConfirm = { viewModel.deletePdf(pdfEntity) },
        initialInput = pdfEntity.name
    )


    BlackActionDialog(
        showDialog = showUpdateDialog,
        actionType = DialogActionType.UPDATE,
        initialInput = pdfEntity.name,
        onConfirm = {
            val date = Date()
            if (it.isNotEmpty()) {

                renameFile(
                    context = context,
                    oldName = fileName,
                    newName = "$it.pdf"
                )


                viewModel.insertPdf(
                    pdfModel = PdfModel(
                        id = pdfEntity.id,
                        size = pdfEntity.size,
                        name = "$it.pdf",
                        lastModifiedTime = date.toString()
                    )
                )
            }

        }
    )
}


enum class DialogActionType(
    val title: String,
    val message: String,
    val confirmText: String,
    val icon: ImageVector,
    val iconTint: Color,
    val confirmButtonColor: Color,
    val showInput: Boolean = false // true only for update dialog
) {
    DELETE(
        title = "Delete PDF",
        message = "Are you sure you want to delete this file? This action cannot be undone.",
        confirmText = "Delete",
        icon = Icons.Default.DeleteForever,
        iconTint = Color(0xFFFF5252),
        confirmButtonColor = Color(0xFFB71C1C),
        showInput = false
    ),
    UPDATE(
        title = "Update PDF",
        message = "Enter new details for this file:",
        confirmText = "Update",
        icon = Icons.Default.Edit,
        iconTint = Color(0xFF4CAF50),
        confirmButtonColor = Color(0xFF2E7D32),
        showInput = true
    )
}

@Composable
fun BlackActionDialog(
    showDialog: MutableState<Boolean>,
    actionType: DialogActionType,
    onConfirm: (String) -> Unit, // pass input text for update, "" for delete
    dismissText: String = "Cancel",
    backgroundGradient: List<Color> = listOf(Color(0xFF0B0B0C), Color(0xFF141414)),
    initialInput: String = "",
) {
    if (!showDialog.value) return

    var inputText by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0x99000000))
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() }
            ) { showDialog.value = false },
        contentAlignment = Alignment.Center
    ) {
        Surface(
            modifier = Modifier
                .padding(horizontal = 28.dp)
                .wrapContentHeight()
                .shadow(elevation = 12.dp, shape = RoundedCornerShape(18.dp)),
            shape = RoundedCornerShape(18.dp),
            color = Color.Transparent
        ) {
            Box(
                modifier = Modifier
                    .background(
                        brush = Brush.verticalGradient(colors = backgroundGradient),
                        shape = RoundedCornerShape(18.dp)
                    )
                    .padding(20.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = actionType.icon,
                        contentDescription = null,
                        tint = actionType.iconTint,
                        modifier = Modifier.size(56.dp)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = actionType.title,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = actionType.message,
                        fontSize = 14.sp,
                        color = Color(0xFFBDBDBD),
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    if (actionType.showInput) {
                        OutlinedTextField(
                            value = inputText,
                            onValueChange = { inputText = it },
                            placeholder = { Text("Type here...") },
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White,
                                cursorColor = Color(0xFF4CAF50),
                                focusedBorderColor = Color(0xFF4CAF50),
                                unfocusedBorderColor = Color(0xFF777777),

                                ),
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(modifier = Modifier.height(20.dp))
                    } else {
                        Spacer(modifier = Modifier.height(20.dp))
                    }

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TextButton(
                            onClick = { showDialog.value = false }
                        ) {
                            Text(
                                text = dismissText,
                                color = Color(0xFFBDBDBD),
                                fontWeight = FontWeight.Medium
                            )
                        }

                        Button(
                            onClick = {
                                onConfirm(inputText)
                                showDialog.value = false
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = actionType.confirmButtonColor),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(
                                text = actionType.confirmText,
                                color = Color.White,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }
        }
    }
}