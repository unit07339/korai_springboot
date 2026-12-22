package com.korai.study05.domain.posts.mapper;

import com.korai.study05.domain.posts.entity.Post;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PostMapper {
    int insert(Post post);
    List<Post> findPosts(@Param("offset") int  offset, @Param("size") int size);
    int countPosts();
} // 메서드명 insert 라고 안해도 됨. i 라고 하면 xml의 id가 i가 됨

