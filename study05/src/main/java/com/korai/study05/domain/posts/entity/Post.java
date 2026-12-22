package com.korai.study05.domain.posts.entity;

import com.korai.study05.domain.posts.dto.PostResp;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Post {
    private int postId;
    private int userId;
    private String title;
    private String content;

    public PostResp toPostResp() {
        return new PostResp(postId, userId, title, content);
    }
}
