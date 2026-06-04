package com.finshot.bulletin.dto

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

data class ReqUpdatePost(
    val id: Long,

    @field:NotBlank
    @field:Size(max = 100)
    val title: String,

    @field:NotBlank
    @field:Size(max = 10)
    val author: String,

    @field:NotBlank
    val content: String,

    @field:NotBlank
    @field:Size(min = 4, max = 50)
    val password: String,
)