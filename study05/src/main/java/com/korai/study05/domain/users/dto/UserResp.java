package com.korai.study05.domain.users.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResp {
    private int userId;
    private String username;
    private String name;
    private String email;
} // PASSWORD 는 응답 데이터로 사용하면 안됨
