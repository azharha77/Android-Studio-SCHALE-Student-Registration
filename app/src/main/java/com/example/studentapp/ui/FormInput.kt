package com.example.studentapp.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.studentapp.R
import com.example.studentapp.data.DummyData
import com.example.studentapp.ui.theme.ShittimCardBorder
import com.example.studentapp.ui.theme.ShittimPrimary
import com.example.studentapp.ui.theme.ShittimText

@Composable
fun FormInput(
    nama: String,
    email: String,
    alamat: String,
    nomorTelepon: String,
    academy: String,
    affiliation: String,

    onAcademyChange: (String) -> Unit,
    onAffiliationChange: (String) -> Unit,
    onNamaChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onAlamatChange: (String) -> Unit,
    onNomorTeleponChange: (String) -> Unit,
    onTambahClick: () -> Unit,

    errorNama: String? = null,
    errorEmail: String? = null,
    errorAlamat: String? = null,
    errorTelepon: String? = null,
    errorAcademy: String? = null,
    errorAffiliation: String? = null
) {
    Card(
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.72f)),
        border = BorderStroke(1.dp, ShittimCardBorder)
    ) {
        Column(modifier = Modifier.padding(22.dp)) {
            val fieldColors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = ShittimPrimary,
                unfocusedBorderColor = Color.White.copy(alpha = 0.5f),
                focusedLeadingIconColor = ShittimPrimary,
                unfocusedLeadingIconColor = Color.Gray,
                focusedContainerColor = Color.White.copy(alpha = 0.35f),
                unfocusedContainerColor = Color.White.copy(alpha = 0.25f),
                errorBorderColor = Color.Red,
                errorLabelColor = Color.Red,
                errorLeadingIconColor = Color.Red,
                errorSupportingTextColor = Color.Red
            )

            CustomTextField(
                value = nama,
                onValueChange = onNamaChange,
                label = "Student Name",
                icon = painterResource(id = R.drawable.person_24px),
                colors = fieldColors,
                isError = errorNama != null,
                supportingText = errorNama
            )

            Spacer(modifier = Modifier.height(16.dp))

            CustomTextField(
                value = email,
                onValueChange = onEmailChange,
                label = "Email",
                icon = painterResource(id = R.drawable.alternate_email_24px),
                colors = fieldColors,
                isError = errorEmail != null,
                supportingText = errorEmail
            )

            Spacer(modifier = Modifier.height(16.dp))

            CustomTextField(
                value = alamat,
                onValueChange = onAlamatChange,
                label = "Address",
                icon = painterResource(id = R.drawable.location_on_24px),
                colors = fieldColors,
                isError = errorAlamat != null,
                supportingText = errorAlamat
            )

            Spacer(modifier = Modifier.height(16.dp))

            CustomTextField(
                value = nomorTelepon,
                onValueChange = onNomorTeleponChange,
                label = "Phone Number",
                icon = painterResource(id = R.drawable.call_24px),
                colors = fieldColors,
                isError = errorTelepon != null,
                supportingText = errorTelepon
            )

            Spacer(modifier = Modifier.height(16.dp))

            AcademyDropdown(
                selectedAcademy = academy,
                onAcademyChange = onAcademyChange,
                colors = fieldColors,
                isError = errorAcademy != null,
                supportingText = errorAcademy
            )

            Spacer(modifier = Modifier.height(16.dp))

            CustomTextField(
                value = affiliation,
                onValueChange = onAffiliationChange,
                label = "Affiliation",
                icon = painterResource(id = R.drawable.groups_24px),
                colors = fieldColors,
                isError = errorAffiliation != null,
                supportingText = errorAffiliation
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = onTambahClick,
                modifier = Modifier.fillMaxWidth().height(58.dp),
                shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ShittimPrimary.copy(alpha = 0.18f),
                    contentColor = ShittimText
                )
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.add_24px),
                    contentDescription = null
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Register Student")
            }
        }
    }
}

@Composable
private fun CustomTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    icon: Painter,
    colors: TextFieldColors,
    isError: Boolean = false,
    supportingText: String? = null
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        leadingIcon = { Icon(painter = icon, contentDescription = null) },
        supportingText = supportingText?.let { { Text(it) } },
        isError = isError,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = colors
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AcademyDropdown(
    selectedAcademy: String,
    onAcademyChange: (String) -> Unit,
    colors: TextFieldColors,
    isError: Boolean = false,
    supportingText: String? = null
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {
        OutlinedTextField(
            value = selectedAcademy,
            onValueChange = {},
            readOnly = true,
            label = { Text("Academy") },
            leadingIcon = {
                Icon(
                    painter = painterResource(id = R.drawable.school_24px),
                    contentDescription = null
                )
            },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            supportingText = supportingText?.let { { Text(it) } },
            isError = isError,
            modifier = Modifier
                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryEditable, true)
                .fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = colors
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            DummyData.academyList.forEach { item ->
                DropdownMenuItem(
                    text = { Text(item) },
                    onClick = {
                        onAcademyChange(item)
                        expanded = false
                    }
                )
            }
        }
    }
}
