package com.codinghits.docscanner.useCase

import com.codinghits.docscanner.repo.Repo
import javax.inject.Inject

class GetAllPdfUseCase @Inject constructor(
    private val repo: Repo
) {

    suspend fun getAllPdfUseCase() = repo.getAllPdf()
}