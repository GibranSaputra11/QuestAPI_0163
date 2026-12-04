@file:OptIn(InternalSerializationApi::class)
package com.ktp.database.viewmodel

import com.ktp.database.modeldata.DataSiswa
import kotlinx.serialization.InternalSerializationApi

sealed interface StatusUIDetail {
    data class Success(val satusiswa: DataSiswa) : StatusUIDetail
    object Error : StatusUIDetail
    object Loading : StatusUIDetail
}