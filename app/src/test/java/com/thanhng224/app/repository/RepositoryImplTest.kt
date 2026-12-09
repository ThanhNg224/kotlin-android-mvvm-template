package com.thanhng224.app.repository

import com.thanhng224.app.model.Dimensions
import com.thanhng224.app.model.Meta
import com.thanhng224.app.model.ProductDetailsDto
import com.thanhng224.app.network.ApiService
import com.thanhng224.app.util.ApiState
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Assert.assertThrows
import org.junit.Test
import java.io.IOException

class RepositoryImplTest {
    @Test
    fun returnsSuccessfulProduct() = runBlocking {
        val sample = ProductDetailsDto(
            availabilityStatus = "In stock",
            brand = "Sample",
            category = "sample",
            description = "Offline fixture",
            dimensions = Dimensions(depth = 1.0, height = 1.0, width = 1.0),
            discountPercentage = 0.0,
            id = 1,
            images = emptyList(),
            meta = Meta(barcode = "", createdAt = "", qrCode = "", updatedAt = ""),
            minimumOrderQuantity = 1,
            price = 10.0,
            rating = 4.0,
            returnPolicy = "",
            reviews = emptyList(),
            shippingInformation = "",
            sku = "sample-1",
            stock = 1,
            tags = emptyList(),
            thumbnail = "",
            title = "Sample product",
            warrantyInformation = "",
            weight = 1
        )
        assertEquals(ApiState.Success(sample), repository { sample }.getProductDetails())
    }

    @Test
    fun mapsTransportFailureToError() = runBlocking {
        val result = repository { throw IOException("Offline") }.getProductDetails()
        assertEquals(ApiState.Error("Offline"), result)
    }

    @Test
    fun propagatesCancellation() {
        val cancellation = CancellationException("Request cancelled")
        val failure = assertThrows(CancellationException::class.java) {
            runBlocking { repository { throw cancellation }.getProductDetails() }
        }
        assertSame(cancellation, failure)
    }

    private fun repository(load: suspend () -> ProductDetailsDto): RepositoryImpl =
        RepositoryImpl(object : ApiService {
            override suspend fun getProductDetails(): ProductDetailsDto = load()
        })
}
