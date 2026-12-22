package com.korai.study05.domain.posts.controller;

import com.korai.study05.domain.posts.dto.CreatePostReq;
import com.korai.study05.domain.posts.dto.PostResp;
import com.korai.study05.domain.posts.service.PostService;
import com.korai.study05.global.response.ApiResponse;
import com.korai.study05.global.response.PageResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody CreatePostReq createPostReq) {
        System.out.println(createPostReq);
        return ResponseEntity.ok(ApiResponse.ok(postService.register(createPostReq)));
    }

//    @GetMapping
//    public ResponseEntity<?> getPosts(@RequestParam int page, @RequestParam int rowCount) {
//        System.out.println("페이지 번호호호: " + page);
//        System.out.println("행행 개수: " + rowCount);
//        return ResponseEntity.ok("abc");
//    }

//    @GetMapping
//    public ResponseEntity<?> getPosts(@RequestParam int page, @RequestParam int rowCount) {
//        System.out.println("페이지 번호호호: " + page);
//        System.out.println("행행 개수: " + rowCount);
//        return ResponseEntity.ok(List.of());
//    }
    // 아래 코드 모르면 제네릭 공부
    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<PostResp>>> getPosts(@RequestParam int page, @RequestParam int size) {

        return ResponseEntity.ok(ApiResponse.ok(postService.getPosts(page, size)));
    }
}
