package com.example.studentapp.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.studentapp.R
import com.example.studentapp.data.Siswa
import com.example.studentapp.ui.theme.ShittimCardBorder
import com.example.studentapp.ui.theme.ShittimPrimary
import com.example.studentapp.ui.theme.ShittimSubText
import com.example.studentapp.ui.theme.ShittimText
import com.example.studentapp.viewmodel.StudentViewModel

@Composable
fun HomeScreen(
    viewModel: StudentViewModel,
    onEdit: (Siswa) -> Unit
) {
    var search by remember { mutableStateOf("") }
    val siswaList by viewModel.siswaList.collectAsState()
    val isAscending by viewModel.isAscending.collectAsState()
    var expandedStudentId by remember { mutableStateOf<Int?>(null) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item { HeaderSection() }

        item {
            SortableSearchBar(
                search = search,
                onSearchChange = { search = it; viewModel.updateSearch(it) },
                isAscending = isAscending,
                onSortToggle = { viewModel.toggleSort() }
            )
        }

        if (siswaList.isEmpty()) item { EmptyState() }

        items(siswaList) { siswa ->
            StudentItem(
                siswa = siswa,
                isExpanded = expandedStudentId == siswa.id,
                onToggleDetails = {
                    expandedStudentId = if (expandedStudentId == siswa.id) null else siswa.id
                },
                onDelete = { viewModel.hapusSiswa(siswa) },
                onEdit = { onEdit(siswa) }
            )
        }

        item { Spacer(modifier = Modifier.height(90.dp)) }
    }
}

@Composable
private fun HeaderSection() {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
    ) {
        Image(
            painter = painterResource(id = R.drawable.schale),
            contentDescription = "Schale Logo",
            modifier = Modifier.size(64.dp),
            colorFilter = ColorFilter.tint(Color.Black)
        )

        Spacer(modifier = Modifier.width(8.dp))
        
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "S.C.H.A.L.E STUDENT DATABASE",
                fontSize = 24.sp,
                fontWeight = FontWeight.Black,
                color = ShittimText,
                letterSpacing = 1.6.sp
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Student Management Terminal",
                color = ShittimSubText,
                fontSize = 14.sp
            )
        }
    }
}

@Composable
private fun SortableSearchBar(
    search: String,
    onSearchChange: (String) -> Unit,
    isAscending: Boolean,
    onSortToggle: () -> Unit
) {
    var showSortMenu by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        OutlinedTextField(
            value = search,
            onValueChange = onSearchChange,
            leadingIcon = {
                Icon(
                    painter = painterResource(R.drawable.search_24px),
                    contentDescription = null
                )
            },
            label = { Text("Search Student") },
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(22.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = ShittimPrimary,
                unfocusedBorderColor = Color.White.copy(alpha = 0.45f),
                focusedLeadingIconColor = ShittimPrimary,
                unfocusedLeadingIconColor = Color.Gray,
                focusedContainerColor = Color.White.copy(alpha = 0.32f),
                unfocusedContainerColor = Color.White.copy(alpha = 0.22f),
                focusedTextColor = ShittimText,
                unfocusedTextColor = ShittimText,
                cursorColor = ShittimPrimary
            )
        )

        Spacer(modifier = Modifier.width(12.dp))

        Box {
            IconButton(
                onClick = { showSortMenu = true },
                modifier = Modifier
                    .size(54.dp)
                    .background(
                        color = Color.White.copy(alpha = 0.32f),
                        shape = RoundedCornerShape(18.dp)
                    ),
                colors = IconButtonDefaults.iconButtonColors(contentColor = ShittimPrimary)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.sort_24px),
                    contentDescription = "Sort Options"
                )
            }

            DropdownMenu(
                expanded = showSortMenu,
                onDismissRequest = { showSortMenu = false },
                modifier = Modifier.background(Color.White)
            ) {
                DropdownMenuItem(
                    text = { Text("Ascending (A-Z)") },
                    onClick = {
                        if (!isAscending) onSortToggle()
                        showSortMenu = false
                    },
                    leadingIcon = {
                        if (isAscending) Icon(
                            painter = painterResource(id = R.drawable.check_24px),
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                )
                DropdownMenuItem(
                    text = { Text("Descending (Z-A)") },
                    onClick = {
                        if (isAscending) onSortToggle()
                        showSortMenu = false
                    },
                    leadingIcon = {
                        if (!isAscending) Icon(
                            painter = painterResource(id = R.drawable.check_24px),
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                )
            }
        }
    }
}

@Composable
private fun EmptyState() {
    Card(
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.58f)),
        border = BorderStroke(1.dp, ShittimCardBorder)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                painter = painterResource(id = R.drawable.groups_24px),
                contentDescription = null,
                tint = ShittimPrimary,
                modifier = Modifier.size(42.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "NO STUDENT DATA",
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.2.sp,
                color = ShittimText
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(text = "No registered students detected in the system.", color = ShittimSubText)
        }
    }
}