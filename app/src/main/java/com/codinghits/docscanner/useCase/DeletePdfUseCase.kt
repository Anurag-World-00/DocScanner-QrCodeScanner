package com.codinghits.docscanner.useCase

import com.codinghits.docscanner.model.PdfModel
import com.codinghits.docscanner.repo.Repo
import javax.inject.Inject

class DeletePdfUseCase @Inject constructor(
    private val repo: Repo
) {

    suspend fun deletePdfUseCase(pdfModel: PdfModel) = repo.delete(pdfModel)
}