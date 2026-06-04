package com.finshot.bulletin.controller

import com.finshot.bulletin.service.PostService
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping

@Controller
@RequestMapping("/view/posts")
class PageController(
    private val postService: PostService
) {
    @GetMapping
    fun listPosts(model: Model): String {
        model.addAttribute("posts", postService.getGrid())
        return "posts"
    }

    @GetMapping("/{id}")
    fun postDetail(
        @PathVariable id: Long,
        model: Model
    ): String {
        model.addAttribute("post", postService.getPost(id))
        return "detail-post"
    }

    @GetMapping("/create")
    fun createPage() = "create-post"

    @GetMapping("/{id}/update")
    fun updatePage(
        @PathVariable id: Long,
        model: Model
    ): String {
        model.addAttribute("post", postService.getPost(id))
        return "update-post"
    }

    @GetMapping("/{id}/delete")
    fun deletePage(
        @PathVariable id: Long,
        model: Model
    ): String {
        model.addAttribute("post",postService.getPost(id))
        return "delete-post"
    }
}