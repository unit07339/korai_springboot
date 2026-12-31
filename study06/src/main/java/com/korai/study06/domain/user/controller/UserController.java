package com.korai.study06.domain.user.controller;

import com.korai.study06.global.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<?>> getUser(@PathVariable int userId) {
        return ResponseEntity.ok(ApiResponse.ok("정상응답!!"));
    }
}





//@GetMapping("/{userId}")               // GET /api/users/1
//getUser(@PathVariable int userId)      // 주소의 1을 userId에 넣음
//return ResponseEntity.ok(ApiResponse.ok("정상응답!!"));