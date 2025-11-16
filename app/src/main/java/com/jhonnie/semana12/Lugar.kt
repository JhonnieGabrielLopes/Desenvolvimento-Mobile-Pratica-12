package com.jhonnie.semana12

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Lugar(
    val nome : String,
    val imagem : Int,
    val imagens : List<Int>,
    val descricao : String
) : Parcelable
