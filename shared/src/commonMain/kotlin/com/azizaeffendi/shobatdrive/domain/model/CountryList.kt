package com.azizaeffendi.shobatdrive.domain.model

data class CountryList(
    val countries: List<Country>,
    val detected: Country?
)
