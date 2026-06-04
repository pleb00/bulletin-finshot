package com.finshot.bulletin.service

import com.finshot.bulletin.dto.ReqCreatePost
import com.finshot.bulletin.dto.ReqDeletePost
import com.finshot.bulletin.dto.ReqUpdatePost
import com.finshot.bulletin.dto.ResPost
import com.finshot.bulletin.entity.Post
import com.finshot.bulletin.repo.PostRepo
import org.springframework.stereotype.Service
import java.time.LocalDate

@Service
class PostService(
    private val postRepo: PostRepo
) {
    fun getGrid() = postRepo.findAllByFlagActiveOrderById(true)

    fun getPost(id: Long): ResPost {
        val post = postRepo.findById(id)
            .orElseThrow { NoSuchElementException("Post not found") }

        post.views += 1
        postRepo.save(post)

        return ResPost(
            id = post.id,
            createdAt = post.createdAt,
            updatedAt = post.updatedAt,
            author = post.author,
            title = post.title,
            content = post.content,
            views = post.views,
        )
    }

    fun createPost(
        dto: ReqCreatePost
    ): ResPost {

        if(dto.author.length > 10) throw IllegalArgumentException("Author name must not exceed 10 characters")
        if(dto.title.length > 100) throw IllegalArgumentException("Title name must not exceed 100 characters")
        if(dto.password.length !in 5 ..50) throw IllegalArgumentException("Password length must between 5 and 50 characters")

        val post = Post(
            author = dto.author,
            password = dto.password,

            title = dto.title,
            content = dto.content,

            views = 0,
            flagActive = true,
            createdAt = LocalDate.now(),
            updatedAt = null
        )

        postRepo.save(post)

        return ResPost(
            id = post.id,
            createdAt = post.createdAt,
            updatedAt = post.updatedAt,
            author = post.author,
            title = post.title,
            content = post.content,
            views = post.views,
        )
    }

    fun updatePost(
        id: Long,
        dto: ReqUpdatePost
    ): ResPost {
        val post = postRepo.findById(id)
            .orElseThrow { NoSuchElementException("Post not found") }

        post.title = dto.title
        post.author = dto.author
        post.content = dto.content
        post.updatedAt = LocalDate.now()

        if(dto.password == post.password) {
            val updatedPost = postRepo.save(post)
        } else {
            throw IllegalStateException("Wrong password")
        }


        return ResPost(
            id = post.id,
            createdAt = post.createdAt,
            updatedAt = post.updatedAt,
            author = post.author,
            title = post.title,
            content = post.content,
            views = post.views,
        )
    }

    fun deletePost(
        id: Long,
        dto: ReqDeletePost
    ): ResPost {
        val post = postRepo.findById(id)
            .orElseThrow { NoSuchElementException("Post not found") }

        println(dto.password)
        println(post.password)

        if(dto.password == post.password) {
            post.flagActive = false
            post.updatedAt = LocalDate.now()
        } else {
            throw IllegalArgumentException("Wrong password")
        }

        val deletedPost = postRepo.save(post)

        return ResPost(
            id = post.id,
            createdAt = post.createdAt,
            updatedAt = post.updatedAt,
            author = post.author,
            title = post.title,
            content = post.content,
            views = post.views,
        )
    }
}