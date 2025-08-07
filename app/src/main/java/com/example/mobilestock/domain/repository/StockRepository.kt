package com.example.mobilestock.domain.repository

import com.example.mobilestock.domain.model.CompanyListing
import com.example.mobilestock.util.Resource
import kotlinx.coroutines.flow.Flow

interface StockRepository {
    suspend fun getCompanyListings(
        fetchFromRemote: Boolean,
        query: String
    ): Flow<Resource<List<CompanyListing>>>
}