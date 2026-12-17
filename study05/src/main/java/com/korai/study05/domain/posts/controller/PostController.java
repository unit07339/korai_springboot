package com.korai.study05.domain.posts.controller;

import com.korai.study05.domain.posts.dto.CreatePostReq;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/api/posts")
public class PostController {

    @PostMapping
    public ResponseEntity<?> create(@RequestBody CreatePostReq createPostReq) {
        System.out.println(createPostReq);
        return ResponseEntity.ok(null);
    }

//    @GetMapping
//    public ResponseEntity<?> getPosts(@RequestParam int page, @RequestParam int rowCount) {
//        System.out.println("페이지 번호호호: " + page);
//        System.out.println("행행 개수: " + rowCount);
//        return ResponseEntity.ok("abc");
//    }

    @GetMapping
    public ResponseEntity<?> getPosts(@RequestParam int page, @RequestParam int rowCount) {
        System.out.println("페이지 번호호호: " + page);
        System.out.println("행행 개수: " + rowCount);
        return ResponseEntity.ok(List.of());
    }

}
