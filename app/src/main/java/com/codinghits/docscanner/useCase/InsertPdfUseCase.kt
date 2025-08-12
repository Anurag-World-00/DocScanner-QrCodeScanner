package com.codinghits.docscanner.useCase

import com.codinghits.docscanner.model.PdfModel
import com.codinghits.docscanner.repo.Repo
import javax.inject.Inject

class InsertPdfUseCase @Inject constructor(
    private val repo: Repo
) {

    suspend fun insertPdfUseCase(pdfModel: PdfModel) = repo.insertPdf(pdfModel)

}