package com.example.studentapp.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface SiswaDao {
    @Insert
    suspend fun insertSiswa(siswa: Siswa)

    @Update
    suspend fun updateSiswa(siswa: Siswa)

    @Delete
    suspend fun deleteSiswa(siswa: Siswa)

    @Query("SELECT * FROM siswa ORDER BY nama ASC")
    fun getAllSiswa(): Flow<List<Siswa>>

    @Query("SELECT * FROM siswa WHERE nama LIKE '%' || :query || '%' ORDER BY nama ASC")
    fun searchSiswa(query: String): Flow<List<Siswa>>

    @Query("SELECT COUNT(*) FROM siswa WHERE email = :email")
    suspend fun checkEmailExists(email:String): Int

    @Query("SELECT COUNT(*) FROM siswa")
    suspend fun getStudentCount(): Int
}