package com.codinghits.docscanner.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codinghits.docscanner.model.PdfModel
import com.codinghits.docscanner.useCase.DeletePdfUseCase
import com.codinghits.docscanner.useCase.GetAllPdfUseCase
import com.codinghits.docscanner.useCase.InsertPdfUseCase
import com.codinghits.docscanner.utils.ResultedState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class MyViewModel @Inject constructor(
    private val insertPdfUseCase: InsertPdfUseCase,
    private val getAllPdfUseCase: GetAllPdfUseCase,
    private val deletePdfUseCase: DeletePdfUseCase
) : ViewModel() {

    private val _getAllPdfState  = MutableStateFlow(GetAllPdfDc())
    val getAllPdfState = _getAllPdfState.asStateFlow()

    private val _insertPdfState = MutableStateFlow(InsertPdfDc())
    val insertPdfState = _insertPdfState.asStateFlow()

    private val _deletePdfState  =MutableStateFlow(InsertPdfDc())
    val deletePdfState  =_deletePdfState.asStateFlow()


    init {
        getPdf()
    }

    fun getPdf(){
        viewModelScope.launch {
            getAllPdfUseCase.getAllPdfUseCase().collectLatest {
                when(it){
                    is ResultedState.Error -> {
                        _getAllPdfState.value = GetAllPdfDc(error = it.message)
                    }
                    ResultedState.Loading -> {
                        _getAllPdfState.value = GetAllPdfDc(loading = true)
                    }
                    is ResultedState.Success ->{
                        _getAllPdfState.value = GetAllPdfDc(data = it.data)
                    }
                }
            }
        }
    }

    fun insertPdf(pdfModel: PdfModel){
        viewModelScope.launch {
            insertPdfUseCase.insertPdfUseCase(pdfModel).collectLatest {
                when(it){
                    is ResultedState.Error -> {
                        _insertPdfState.value = InsertPdfDc(error = it.message)
                    }
                    ResultedState.Loading ->{
                        _insertPdfState.value = InsertPdfDc(loading = true)
                    }
                    is ResultedState.Success ->{
                        _insertPdfState.value = InsertPdfDc(data = it.data)
                        getPdf()
                    }
                }
            }
        }
    }

    fun deletePdf(pdfModel: PdfModel){
        viewModelScope.launch {
            deletePdfUseCase.deletePdfUseCase(pdfModel).collectLatest {
                when(it){
                    is ResultedState.Error -> {
                        _deletePdfState.value = InsertPdfDc(error = it.message)
                    }
                    ResultedState.Loading ->{
                        _deletePdfState.value = InsertPdfDc(loading = true)
                    }
                    is ResultedState.Success ->{
                        _deletePdfState.value = InsertPdfDc(data = it.data)
                        getPdf()
                    }
                }
            }
        }
    }




}

data class GetAllPdfDc(
    val data : List<PdfModel> = emptyList(),
    val error : String = "",
    val loading : Boolean = false
)
data class InsertPdfDc(
    val data : String = "",
    val error : String = "",
    val loading : Boolean = false
)