package com.example.studentapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.studentapp.R
import com.example.studentapp.ui.theme.ShittimSubText
import com.example.studentapp.ui.theme.ShittimText
import com.example.studentapp.viewmodel.StudentViewModel

@Composable
fun RegisterScreen(
    viewModel: StudentViewModel,
    onBack: () -> Unit
) {
    var nama by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var alamat by remember { mutableStateOf("") }
    var nomorTelepon by remember { mutableStateOf("") }
    var academy by remember { mutableStateOf("") }
    var affiliation by remember { mutableStateOf("") }

    var errorMsg by remember { mutableStateOf<String?>(null) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        item {
            Text(
                text = "REGISTRATION TERMINAL",
                style = MaterialTheme.typography.headlineMedium,
                fontSize = 24.sp,
                fontWeight = FontWeight.Black,
                color = ShittimText
            )
            
            Spacer(modifier = Modifier.height(4.dp))
            
            Text(
                text = "Input student credentials to initialize database entry",
                color = ShittimSubText,
                fontSize = 14.sp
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
                    viewModel.tambahSiswa(
                        nama,
                        email,
                        alamat,
                        nomorTelepon,
                        academy,
                        affiliation,
                        R.drawable.default_profile
                    ) { result ->
                        if (result.contains("berhasil")) {
                            onBack() // Go back home on success
                        } else {
                            errorMsg = result
                        }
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
                shape = RoundedCornerShape(18.dp)
            ) {
                Text("Cancel")
            }
        }
    }
}
