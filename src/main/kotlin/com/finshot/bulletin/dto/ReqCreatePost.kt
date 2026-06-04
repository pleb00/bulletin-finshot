package com.finshot.bulletin.dto

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

data class ReqCreatePost(
    @field:NotBlank
    val title: String,

    @field:NotBlank
    val author: String,

    @field:NotBlank
    val content: String,

    @field:NotBlank
    val password: String,

)