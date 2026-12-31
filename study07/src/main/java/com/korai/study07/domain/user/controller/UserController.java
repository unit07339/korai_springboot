package com.korai.study07.domain.user.controller;

import com.korai.study07.global.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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