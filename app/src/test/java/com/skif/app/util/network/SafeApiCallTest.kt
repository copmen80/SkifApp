package com.skif.app.util.network

import kotlinx.coroutines.test.runTest
import kotlinx.serialization.SerializationException
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.net.SocketTimeoutException
import java.net.UnknownHostException

class SafeApiCallTest {

    @Test
    fun `safeApiCall returns Success when block succeeds`() = runTest {
        val result = safeApiCall { "hello" }

        assertTrue(result is DataResult.Success)
        assertEquals("hello", (result as DataResult.Success).data)
    }

    @Test
    fun `safeApiCall maps UnknownHostException to NoInternet`() = runTest {
        val result = safeApiCall<String> { throw UnknownHostException() }

        assertTrue(result is DataResult.Failure)
        assertEquals(AppError.Network.NoInternet, (result as DataResult.Failure).error)
    }

    @Test
    fun `safeApiCall maps SocketTimeoutException to Timeout`() = runTest {
        val result = safeApiCall<String> { throw SocketTimeoutException() }

        assertTrue(result is DataResult.Failure)
        assertEquals(AppError.Network.Timeout, (result as DataResult.Failure).error)
    }

    @Test
    fun `safeApiCall maps IOException to ServerUnavailable`() = runTest {
        val result = safeApiCall<String> { throw java.io.IOException("connection reset") }

        assertTrue(result is DataResult.Failure)
        assertEquals(AppError.Network.ServerUnavailable, (result as DataResult.Failure).error)
    }

    @Test
    fun `safeApiCall maps SerializationException to Serialization error`() = runTest {
        val result = safeApiCall<String> { throw SerializationException("bad json") }

        assertTrue(result is DataResult.Failure)
        val error = (result as DataResult.Failure).error
        assertTrue(error is AppError.Serialization)
        assertEquals("bad json", (error as AppError.Serialization).message)
    }

    @Test
    fun `safeApiCall maps unknown exception to Unexpected`() = runTest {
        val exception = IllegalStateException("something broke")
        val result = safeApiCall<String> { throw exception }

        assertTrue(result is DataResult.Failure)
        val error = (result as DataResult.Failure).error
        assertTrue(error is AppError.Unexpected)
        assertEquals(exception, (error as AppError.Unexpected).throwable)
    }
}
