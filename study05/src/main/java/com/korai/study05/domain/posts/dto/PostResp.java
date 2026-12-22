package com.korai.study05.domain.posts.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PostResp {
    private int postId;
    private int userId;
    private String title;
    private String content;
} // 프론트한테 응답 줄 때 사용하는 객체 (entity- post랑 똑같이 생겼어도 완전 다른 객체 - 하나는 데이터베이스?)
