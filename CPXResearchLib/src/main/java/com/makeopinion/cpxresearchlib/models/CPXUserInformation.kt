package com.makeopinion.cpxresearchlib.models

import java.io.Serializable
import java.util.Date

class CPXUserInformation @JvmOverloads constructor(
    val birthdate: Date? = null,
    val gender: Gender? = null,
    val country: String? = null,
    val zip: String? = null
) : Serializable {
}

enum class Gender {
    male,
    female
}