package com.korai.study05.domain.posts.dto;

import com.korai.study05.domain.posts.entity.Post;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreatePostReq {
    @Min(value = 1) // pattern 은 문자열에만 사용가능
    private int userId;

    @Pattern(regexp = "^.{2,}$", message = "두 글자 이상 입력하세요.")
    private String title;

    @Pattern(regexp = "^.{2,}$", message = "두 글자 이상 입력하세요.")
    private String content;

    public Post toPost() {
        return new Post(0, userId, title, content);
    }
}
