package com.finshot.bulletin.dto

import java.time.LocalDate

data class ResPost(
    val id: Long?,
    val title: String?,
    val author: String?,
    val content: String?,
    val views: Int,
    val createdAt: LocalDate?,
    val updatedAt: LocalDate?,
)