package com.thanhng224.app.repository

import com.thanhng224.app.model.ProductDetailsDto
import com.thanhng224.app.network.ApiService
import com.thanhng224.app.util.ApiState
import kotlinx.coroutines.CancellationException
import javax.inject.Inject

class RepositoryImpl @Inject constructor(
    private val apiService: ApiService
) : Repository {

    override suspend fun getProductDetails(): ApiState<ProductDetailsDto> = try {
        ApiState.Success(apiService.getProductDetails())
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        ApiState.Error(errorMsg = e.message.toString())
    }
}