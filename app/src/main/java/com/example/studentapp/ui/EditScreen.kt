package com.example.studentapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.studentapp.data.Siswa
import com.example.studentapp.viewmodel.StudentViewModel

@Composable
fun EditScreen(
    viewModel: StudentViewModel,
    siswa: Siswa,
    onBack: () -> Unit
) {
    var nama by remember { mutableStateOf(siswa.nama) }
    var email by remember { mutableStateOf(siswa.email) }
    var alamat by remember { mutableStateOf(siswa.alamat) }
    var nomorTelepon by remember { mutableStateOf(siswa.nomorTelepon) }
    var academy by remember { mutableStateOf(siswa.academy) }
    var affiliation by remember { mutableStateOf(siswa.affiliation) }

    var errorMsg by remember { mutableStateOf<String?>(null) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        item {
            Text(
                text = "Edit Student Profile",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(20.dp))

            FormInput(
                nama = nama,
                email = email,
                alamat = alamat,
                nomorTelepon = nomorTelepon,
                academy = academy,
                affiliation = affiliation,

                onNamaChange = { 
                    nama = it
                    if (errorMsg?.contains("Nama") == true) errorMsg = null
                },
                onEmailChange = { 
                    email = it
                    if (errorMsg?.contains("Email") == true) errorMsg = null
                },
                onAlamatChange = { 
                    alamat = it
                    if (errorMsg?.contains("Alamat") == true) errorMsg = null
                },
                onNomorTeleponChange = { 
                    nomorTelepon = it
                    if (errorMsg?.contains("Nomor") == true) errorMsg = null
                },
                onAcademyChange = { 
                    academy = it
                    if (errorMsg?.contains("Academy") == true) errorMsg = null
                },
                onAffiliationChange = { 
                    affiliation = it
                    if (errorMsg?.contains("Affiliation") == true) errorMsg = null
                },
                onTambahClick = {
                    val updatedSiswa = siswa.copy(
                        nama = nama,
                        email = email,
                        alamat = alamat,
                        nomorTelepon = nomorTelepon,
                        academy = academy,
                        affiliation = affiliation
                    )
                    viewModel.editSiswa(updatedSiswa) { result ->
                        if (result.contains("berhasil"))
                            onBack()
                        else
                            errorMsg = result
                    }
                },
                errorNama =
                    if (errorMsg?.contains("Nama") == true) errorMsg else null,
                errorEmail =
                    if (errorMsg?.contains("Email") == true ||
                        errorMsg?.contains("Format") == true) errorMsg else null,
                errorAlamat =
                    if (errorMsg?.contains("Alamat") == true) errorMsg else null,
                errorTelepon =
                    if (errorMsg?.contains("Nomor") == true ||
                        errorMsg?.contains("telepon") == true) errorMsg else null,
                errorAcademy =
                    if (errorMsg?.contains("Academy") == true) errorMsg else null,
                errorAffiliation =
                    if (errorMsg?.contains("Affiliation") == true) errorMsg else null
            )
            
            Spacer(modifier = Modifier.height(10.dp))
            
            OutlinedButton(
                onClick = onBack,
                modifier = Modifier.fillMaxWidth(),
                shape = androidx.compose.foundation.shape.RoundedCornerShape(18.dp)
            ) {
                Text("Cancel")
            }
        }
    }
}
