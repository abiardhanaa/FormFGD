package com.example.formfgdapps.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

//Nama : Abiardhana Malik
//NIM : 10119206
//Kelas : AKBUL-1
@Parcelize
data class Participant(
    val nama: String,
    val telepon: String,
    val email: String,
    val gender : String,
    val skillset : List<String>,
    val category : String
): Parcelable
