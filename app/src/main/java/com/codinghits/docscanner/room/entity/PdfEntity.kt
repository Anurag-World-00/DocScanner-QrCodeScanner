package com.codinghits.docscanner.room.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date


@Entity
data class PdfEntity(
    @PrimaryKey(autoGenerate = false)
    val id : String,
    val name : String,
    val size : String,
    val lastModifiedTime : String
)
