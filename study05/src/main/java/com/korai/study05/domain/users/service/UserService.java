package com.korai.study05.domain.users.service;

import com.korai.study05.domain.users.dto.CreateUserReq;
import com.korai.study05.domain.users.entity.User;
import com.korai.study05.domain.users.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserMapper userMapper;

    public Map<String, Object> register(CreateUserReq createUserReq) {
        User user = createUserReq.toUser();
        userMapper.insert(user);
        return Map.of("userId", user.getUserId(), "username", user.getUsername());
    } // 키 벨류 키 벨류
}
