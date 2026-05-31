package com.example.studentapp.data

import androidx.annotation.DrawableRes
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "siswa")
data class Siswa(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nama: String,
    val email: String,
    val alamat: String,
    val nomorTelepon: String,
    val academy: String,
    val affiliation: String,
    @DrawableRes
    val imageRes: Int
)