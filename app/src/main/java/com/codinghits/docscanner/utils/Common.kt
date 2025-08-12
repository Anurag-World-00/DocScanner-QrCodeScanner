package com.codinghits.docscanner.utils

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.core.content.FileProvider
import java.io.File
import java.io.FileOutputStream

fun copyPdfFileToAppDirectory(context: Context, pdfUri: Uri, destinationFileName: String) {
    val inputStream = context.contentResolver.openInputStream(pdfUri)
    val outputStream = File(context.filesDir,destinationFileName)
    FileOutputStream(outputStream).use {
        inputStream?.copyTo(it)
    }

}

fun getFileUri(context: Context , fileName : String) : Uri{
    val file = File(context.filesDir , fileName)
    return FileProvider.getUriForFile(context , "${context.packageName}.provider",file)



}

fun renameFile(context: Context, oldName: String, newName: String): Boolean {
    val oldFile = File(context.filesDir, oldName)
    val newFile = File(context.filesDir, newName)

    return if (oldFile.exists()) {
        oldFile.renameTo(newFile)
    } else {
        false
    }
}

fun sharePdf(context: Context, pdfUri: Uri) {
    val shareIntent = Intent().apply {
        action = Intent.ACTION_SEND
        type = "application/pdf"
        putExtra(Intent.EXTRA_STREAM, pdfUri)
        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    }
    context.startActivity(Intent.createChooser(shareIntent, "Share PDF"))
}

