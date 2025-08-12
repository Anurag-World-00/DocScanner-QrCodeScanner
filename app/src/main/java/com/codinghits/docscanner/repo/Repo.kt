package com.codinghits.docscanner.repo

import com.codinghits.docscanner.model.PdfModel
import com.codinghits.docscanner.utils.ResultedState
import kotlinx.coroutines.flow.Flow

interface Repo {



    suspend fun getAllPdf() : Flow<ResultedState<List<PdfModel>>>

    suspend fun insertPdf(pdfModel: PdfModel) : Flow<ResultedState<String>>

    suspend fun delete(pdfModel: PdfModel) : Flow<ResultedState<String>>

}