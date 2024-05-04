
package com.study.post.controller;

import com.study.post.entity.Post;
import com.study.post.service.PostService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Controller
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping("/post/writePage")
    public String boardWritePage() {

        return "postWrite";
    }

    @PostMapping("/post/write")
    public String write(Post post, Model model, MultipartFile file) throws IOException {
        postService.write(post, file);

        model.addAttribute("message", "글 작성이 완료되었습니다.");
        model.addAttribute("searchUrl", "/post/list");

        return "message";
    }

    @GetMapping("/post/list")
    public String postList(Model model, @PageableDefault(page = 0, size = 10, sort = "psId", direction = Sort.Direction.DESC) Pageable pageable, String keyword) {

        Page<Post> list = null;

        if(keyword == null) {
            list = postService.postList(pageable);
        } else {
            list = postService.postSearchList(keyword, pageable);
        }

        //페이지 설정
        int nowPage = list.getPageable().getPageNumber();
        int startPage = Math.max(nowPage - 4, 1);
        int endPage = Math.min(nowPage + 5, list.getTotalPages());
        long totalCount = list.getTotalElements();

        model.addAttribute("list", postService.postList(pageable));
        model.addAttribute("nowPage", nowPage);
        model.addAttribute("startPage", startPage);
        model.addAttribute("endPage", endPage);
        model.addAttribute("totalCount", totalCount);

        return "postList";
    }

    @GetMapping("/post/view")
    public String postView(Model model, int psId) {

        model.addAttribute("post", postService.postView(psId));
        return "postView";
    }

    @GetMapping("/post/delete")
    public String postDelete(int psId) {
        postService.postDelete(psId);

        return "redirect:/post/list";
    }

    @GetMapping("/post/modify/{psId}")
    public String boardModfiy(@PathVariable("psId") int psId, Model model) {
        model.addAttribute("post", postService.postView(psId));

        return "postModify";
    }

    @PostMapping("/post/update/{psId}")
    public String boardUpdate(@PathVariable("psId") int psId, Post post, MultipartFile file) throws IOException {
        postService.write(post, file);

        return "redirect:/post/list";
    }
}
