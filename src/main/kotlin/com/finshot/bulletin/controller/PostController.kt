package com.finshot.bulletin.controller

import com.finshot.bulletin.dto.ReqCreatePost
import com.finshot.bulletin.dto.ReqDeletePost
import com.finshot.bulletin.dto.ReqUpdatePost
import com.finshot.bulletin.service.PostService
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/posts")
class PostController(
    private val postService: PostService
) {
    @GetMapping("/{id}")
    fun getPost(@PathVariable id: Long) = postService.getPost(id)

    @GetMapping
    fun getGrid() = postService.getGrid()

    @PostMapping
    fun createPost(
        @RequestBody @Valid post: ReqCreatePost,
    ) = postService.createPost(post)

    @PutMapping("/{id}")
    fun updatePost(
        @PathVariable id: Long,
        @RequestBody @Valid post: ReqUpdatePost,
    ) = postService.updatePost(id,post)

    @DeleteMapping("/{id}")
    fun deletePost(
        @PathVariable id: Long,
        @RequestBody post: ReqDeletePost
    ) = postService.deletePost(id, post)
}