package com.finshot.bulletin.dto

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

data class ReqDeletePost(
    @field:NotBlank
    @field:Size(min = 4, max = 50)
    val password: String,
)