package com.codinghits.docscanner.utils

sealed class ResultedState<out T> {

    data class Success<T>(val data : T) : ResultedState<T>()
    data class Error(val message : String) : ResultedState<Nothing>()
    data object Loading : ResultedState<Nothing>()


}