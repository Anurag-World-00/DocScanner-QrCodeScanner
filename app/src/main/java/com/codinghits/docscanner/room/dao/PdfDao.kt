package com.codinghits.docscanner.room.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Upsert
import com.codinghits.docscanner.room.entity.PdfEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PdfDao {


    @Upsert
    suspend fun upsertPdf(pdfEntity: PdfEntity)

    @Delete
    suspend fun deletePdf(pdfEntity: PdfEntity)

    @Query("SELECT * FROM PdfEntity")
    fun getAllPdf() : Flow<List<PdfEntity>>






}