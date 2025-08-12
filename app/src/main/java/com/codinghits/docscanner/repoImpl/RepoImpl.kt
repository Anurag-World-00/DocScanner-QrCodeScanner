package com.codinghits.docscanner.repoImpl

import com.codinghits.docscanner.model.PdfModel
import com.codinghits.docscanner.repo.Repo
import com.codinghits.docscanner.room.dao.PdfDao
import com.codinghits.docscanner.utils.ResultedState
import com.codinghits.docscanner.utils.toDomain
import com.codinghits.docscanner.utils.toEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class RepoImpl(
    private val dao: PdfDao
) : Repo {
    override suspend fun getAllPdf(): Flow<ResultedState<List<PdfModel>>> = flow {
        emit(ResultedState.Loading)

        try{
            dao.getAllPdf().collect {
                val data = it.map { it.toDomain() }
                emit(ResultedState.Success(data))
            }
        }catch (e : Exception){
            emit(ResultedState.Error(e.message.toString()))
        }


    }

    override suspend fun insertPdf(pdfModel: PdfModel): Flow<ResultedState<String>> = flow {


        emit(ResultedState.Loading)

        try {

            dao.upsertPdf(pdfModel.toEntity())

            emit(ResultedState.Success("data"))

        }catch (e : Exception){
            emit(ResultedState.Error(e.message.toString()))
        }


    }

    override suspend fun delete(pdfModel: PdfModel): Flow<ResultedState<String>> = flow{
        emit(ResultedState.Loading)

        try {
            dao.deletePdf(pdfModel.toEntity())

            emit(ResultedState.Success("data"))

        }catch (e : Exception){
            emit(ResultedState.Error(e.message.toString()))
        }
    }
}