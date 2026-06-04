package com.finshot.bulletin.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.LocalDate

@Entity
@Table(
    schema = "public",
    name = "posts",
)
data class Post (
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_post")
    var id: Long? = null,

    @Column(name = "title")
    var title: String? = null,

    @Column(name = "author")
    var author: String? = null,

    @Column(name = "password")
    var password: String? = null,

    @Column(name = "content")
    var content: String? = null,

    @Column(name = "views")
    var views: Int = 0,

    @Column(name = "flag_active")
    var flagActive: Boolean = false,

    @Column(name = "created_at")
    var createdAt: LocalDate? = null,

    @Column(name = "updated_at")
    var updatedAt: LocalDate? = null,
)