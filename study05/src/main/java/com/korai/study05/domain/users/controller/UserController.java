package com.korai.study05.domain.users.controller;

import com.korai.study05.domain.users.dto.CreateUserReq;
import com.korai.study05.domain.users.service.UserService;
import com.korai.study05.global.response.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody CreateUserReq createUserReq) {
        System.out.println(createUserReq);
        return ResponseEntity.ok(ApiResponse.ok(userService.register(createUserReq))); // 매개변수에 의해서 <>
    } // 데이터베이스에 추가(생성) // return 이 결과
    // ok 안에 들어가는 게 data // 프론트한테 응답 줄 때 데이터는 responseEntity.ok 안에 넣기

    @GetMapping
    public ResponseEntity<?> getUsers(@RequestParam int page, @RequestParam int size) {
        System.out.println("페이지번호: " + page);
        System.out.println("row개수: " + size);

        return ResponseEntity.ok(ApiResponse.ok(userService.getUsers(page, size)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUser(@PathVariable int id) {
        return ResponseEntity.ok(null);
    }
}

// 요청은 이 함수들이 호출되는 것
// 요청한 대상은 클라이언트
// 요청은 axios나 fetch 등등으로
// 입출구