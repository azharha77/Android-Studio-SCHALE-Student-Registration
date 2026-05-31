package com.example.studentapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.studentapp.data.DummyData
import com.example.studentapp.data.Siswa
import com.example.studentapp.data.SiswaDao
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class StudentViewModel(
    private val dao: SiswaDao
) : ViewModel() {
    init { insertDummyData() }
    private val searchQuery = MutableStateFlow("")
    private val _isAscending = MutableStateFlow(true)
    val isAscending = _isAscending.asStateFlow()

    val siswaList = combine(searchQuery, _isAscending) { query, ascending ->
        Pair(query, ascending)
    }.flatMapLatest { (query, ascending) ->
        val flow = if (query.isBlank())
            dao.getAllSiswa()
        else
            dao.searchSiswa(query)
        
        flow.map { list ->
            if (ascending) list.sortedBy { it.nama.lowercase() }
            else list.sortedByDescending { it.nama.lowercase() }
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(),
        initialValue = emptyList()
    )

    fun updateSearch(query: String) {
        searchQuery.value = query
    }

    fun toggleSort() {
        _isAscending.value = !_isAscending.value
    }

    fun tambahSiswa(
        nama: String,
        email: String,
        alamat: String,
        nomorTelepon: String,
        academy: String,
        affiliation: String,
        imageRes: Int,
        onResult: (String) -> Unit
    ) {
        viewModelScope.launch {
            if (nama.isBlank()) {
                onResult("Nama tidak boleh kosong")
                return@launch
            }

            if (email.isBlank()) {
                onResult("Email tidak boleh kosong")
                return@launch
            }

            if (!email.contains("@")) {
                onResult("Format email tidak valid")
                return@launch
            }

            if (alamat.isBlank()) {
                onResult("Alamat tidak boleh kosong")
                return@launch
            }

            if (nomorTelepon.isBlank()) {
                onResult("Nomor telepon tidak boleh kosong")
                return@launch
            }

            if (academy.isBlank()) {
                onResult("Academy harus dipilih")
                return@launch
            }

            if (dao.checkEmailExists(email) > 0) {
                onResult("Email sudah digunakan")
                return@launch
            }

            dao.insertSiswa(
                Siswa(
                    nama = nama,
                    email = email,
                    alamat = alamat,
                    nomorTelepon = nomorTelepon,
                    academy = academy,
                    affiliation = affiliation,
                    imageRes = imageRes
                )
            )

            onResult("Siswa berhasil ditambahkan")
        }
    }

    fun hapusSiswa(siswa: Siswa) {
        viewModelScope.launch { dao.deleteSiswa(siswa) }
    }

    fun editSiswa(siswa: Siswa, onResult: (String) -> Unit) {
        viewModelScope.launch {
            if (siswa.nama.isBlank()) {
                onResult("Nama tidak boleh kosong")
                return@launch
            }

            if (siswa.email.isBlank()) {
                onResult("Email tidak boleh kosong")
                return@launch
            }

            if (!siswa.email.contains("@")) {
                onResult("Format email tidak valid")
                return@launch
            }

            if (siswa.alamat.isBlank()) {
                onResult("Alamat tidak boleh kosong")
                return@launch
            }

            if (siswa.nomorTelepon.isBlank()) {
                onResult("Nomor telepon tidak boleh kosong")
                return@launch
            }

            if (siswa.academy.isBlank()) {
                onResult("Academy harus dipilih")
                return@launch
            }

            dao.updateSiswa(siswa)
            onResult("Siswa berhasil diperbarui")
        }
    }

    private fun insertDummyData() {
        viewModelScope.launch {
            if (dao.getStudentCount() == 0)
                DummyData.siswaDummy.forEach { dao.insertSiswa(it) }
        }
    }
}