package com.example.studentapp.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.studentapp.R
import com.example.studentapp.data.Siswa
import com.example.studentapp.ui.theme.ShittimPrimary
import com.example.studentapp.ui.theme.ShittimSubText
import com.example.studentapp.ui.theme.ShittimText

@Composable
fun StudentItem(
    siswa: Siswa,
    isExpanded: Boolean,
    onToggleDetails: () -> Unit,
    onDelete: () -> Unit,
    onEdit: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                StudentImage(siswa)

                Spacer(modifier = Modifier.width(18.dp))

                StudentBasicInfo(siswa, modifier = Modifier.weight(1f))
            }

            Spacer(modifier = Modifier.height(18.dp))

            HorizontalDivider(color = Color.LightGray.copy(alpha = 0.5f))

            Spacer(modifier = Modifier.height(14.dp))

            ActionButtons(
                isExpanded = isExpanded,
                onToggleDetails = onToggleDetails,
                onEdit = onEdit,
                onDelete = onDelete
            )

            AnimatedVisibility(
                visible = isExpanded,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Column {
                    Spacer(modifier = Modifier.height(18.dp))
                    HorizontalDivider(color = Color.LightGray.copy(alpha = 0.5f))
                    Spacer(modifier = Modifier.height(18.dp))

                    DetailRow(
                        label = "EMAIL",
                        icon = painterResource(id = R.drawable.alternate_email_24px),
                        text = siswa.email
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    DetailRow(
                        label = "ADDRESS",
                        icon = painterResource(id = R.drawable.location_on_24px),
                        text = siswa.alamat
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    DetailRow(
                        label = "PHONE NUMBER",
                        icon = painterResource(id = R.drawable.call_24px),
                        text = siswa.nomorTelepon
                    )
                }
            }
        }
    }
}

@Composable
private fun StudentImage(siswa: Siswa) {
    Box {
        Image(
            painter = painterResource(id = siswa.imageRes),
            contentDescription = siswa.nama,
            modifier = Modifier
                .size(width = 85.dp, height = 96.dp)
                .clip(RoundedCornerShape(18.dp)),
            contentScale = ContentScale.Crop
        )

        Box(
            modifier = Modifier
                .matchParentSize()
                .clip(RoundedCornerShape(18.dp))
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.12f))
                    )
                )
        )
    }
}

@Composable
private fun StudentBasicInfo(siswa: Siswa, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(
            text = "UID.${1000 + siswa.id}",
            color = ShittimPrimary,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp
        )

        Text(
            text = siswa.nama,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            fontWeight = FontWeight.Black,
            fontSize = 22.sp,
            color = ShittimText
        )

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = ShittimPrimary.copy(alpha = 0.08f),
                border = BorderStroke(1.dp, ShittimPrimary.copy(alpha = 0.15f))
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.school_24px),
                        contentDescription = null,
                        modifier = Modifier.size(14.dp),
                        tint = ShittimPrimary
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = siswa.academy.uppercase(),
                        color = ShittimPrimary,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 10.sp,
                        letterSpacing = 0.5.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .width(2.dp)
                    .height(12.dp)
                    .background(ShittimSubText.copy(alpha = 0.3f))
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = siswa.affiliation,
                color = ShittimSubText,
                fontWeight = FontWeight.Medium,
                fontSize = 13.sp,
                letterSpacing = 0.2.sp
            )
        }
    }
}

@Composable
private fun ActionButtons(
    isExpanded: Boolean,
    onToggleDetails: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        FilledTonalButton(
            onClick = onToggleDetails,
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.filledTonalButtonColors(
                containerColor = ShittimPrimary.copy(alpha = 0.14f),
                contentColor = ShittimText
            )
        ) {
            Icon(
                painter = painterResource(id = R.drawable.visibility_24px),
                contentDescription = null
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = if (isExpanded) "Hide Details" else "Details",
                fontWeight = FontWeight.Bold
            )
        }

        ActionButton(
            icon = painterResource(R.drawable.edit_24px),
            contentDescription = "Edit Student",
            onClick = onEdit,
            tint = ShittimPrimary
        )

        ActionButton(
            icon = painterResource(R.drawable.delete_24px),
            contentDescription = "Delete Student",
            onClick = onDelete,
            tint = Color(0xFFEF6B6B)
        )
    }
}

@Composable
private fun ActionButton(
    icon: Painter,
    contentDescription: String,
    onClick: () -> Unit,
    tint: Color
) {
    IconButton(onClick = onClick) {
        Icon(
            painter = icon,
            contentDescription = contentDescription,
            tint = tint
        )
    }
}
