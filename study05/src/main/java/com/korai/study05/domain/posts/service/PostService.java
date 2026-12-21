package com.korai.study05.domain.posts.service;

import com.korai.study05.domain.posts.dto.CreatePostReq;
import com.korai.study05.domain.posts.entity.Post;
import com.korai.study05.domain.posts.mapper.PostMapper;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class PostService {
    private final PostMapper postMapper;

    public Map<String, Object> register(CreatePostReq createPostReq) {
        Post post = createPostReq.toPost();
        postMapper.insert(post);
        return Map.of("postId", post.getPostId(), "title", post.getTitle());
    }
}
