package com.ktp.database.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.ktp.database.modeldata.DataSiswa
import com.ktp.database.modeldata.DetailSiswa
import com.ktp.database.modeldata.UIStateSiswa
import com.ktp.database.modeldata.toDataSiswa
import com.ktp.database.repositori.RepositoryDataSiswa
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException


class EntryViewModel(private val repositoryDataSiswa: RepositoryDataSiswa) : ViewModel() {
    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    /* Fungsi untuk memvalidasi input */
    private fun validasiInput(uiState: DetailSiswa = uiStateSiswa.detailSiswa): Boolean {
        return with(uiState) {
            nama.isNotBlank() && alamat.isNotBlank() && telpon.isNotBlank()
        }
    }

    fun updateUiState(detailSiswa: DetailSiswa) {
        uiStateSiswa =
            UIStateSiswa(
                detailSiswa = detailSiswa,
                isEntryValid = validasiInput(detailSiswa)
            )
    }

    /* Fungsi untuk menyimpan data yang di-entry */
    suspend fun addSiswa(): Boolean {
        return if (validasiInput()) {
            try {
                val sip: Response<Void> = repositoryDataSiswa.postDataSiswa(
                    uiStateSiswa.detailSiswa.toDataSiswa()
                )
                if (sip.isSuccessful) {
                    println("Sukses Tambah Data : ${sip.message()}")
                    true
                } else {
                    println("Gagal tambah data : ${sip.errorBody()}")
                    false
                }
            } catch (e: IOException) {
                e.printStackTrace()
                false
            } catch (e: HttpException) {
                e.printStackTrace()
                false
            } catch (e: Exception) {
                e.printStackTrace()
                false
            }
        } else {
            false
        }
    }
}
