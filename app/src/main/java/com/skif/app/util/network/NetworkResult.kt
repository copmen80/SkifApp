package com.skif.app.util.network

import kotlinx.serialization.SerializationException
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

sealed interface AppError {
    sealed interface Network : AppError {
        object NoInternet : Network
        object Timeout : Network
        object ServerUnavailable : Network
    }
    
    data class Http(val code: Int, val message: String?) : AppError
    data class Serialization(val message: String) : AppError
    data class Unexpected(val throwable: Throwable) : AppError
}

sealed interface DataResult<out T> {
    data class Success<T>(val data: T) : DataResult<T>
    data class Failure(val error: AppError) : DataResult<Nothing>
}

suspend fun <T> safeApiCall(apiCall: suspend () -> T): DataResult<T> {
    return try {
        DataResult.Success(apiCall())
    } catch (e: Exception) {
        DataResult.Failure(when (e) {
            is UnknownHostException -> AppError.Network.NoInternet
            is SocketTimeoutException -> AppError.Network.Timeout
            is HttpException -> AppError.Http(e.code(), e.message())
            is IOException -> AppError.Network.ServerUnavailable
            is SerializationException -> AppError.Serialization(e.message ?: "JSON Error")
            else -> AppError.Unexpected(e)
        })
    }
}
