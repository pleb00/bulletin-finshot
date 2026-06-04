package com.finshot.bulletin.repo

import com.finshot.bulletin.entity.Post
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.List

@Repository
interface PostRepo : JpaRepository<Post, Long> {
    fun findAllByFlagActiveOrderById(flagActive: Boolean): List<Post>
}