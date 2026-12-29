package com.korai.study07.domain.user.service;

//import com.korai.study07.domain.mail.service.MailService;
import com.korai.study07.domain.user.dto.SignupRequest;
//import com.korai.study07.domain.user.dto.TokenPair;
//import com.korai.study07.domain.user.entity.RefreshToken;
import com.korai.study07.domain.user.entity.User;
import com.korai.study07.domain.user.entity.UserCredentials;
//import com.korai.study07.domain.user.entity.UserRoles;
//import com.korai.study07.domain.user.mapper.RefreshTokenMapper;
import com.korai.study07.domain.user.mapper.UserCredentialsMapper;
import com.korai.study07.domain.user.entity.UserCredentials;
import com.korai.study07.domain.user.mapper.UserMapper;
//import com.korai.study07.domain.user.mapper.UserRolesMapper;
import com.korai.study07.domain.user.mapper.UserMapper;
import com.korai.study07.global.exception.BusinessException;
import com.korai.study07.global.exception.ErrorCode;
//import com.korai.study07.global.util.jwt.JwtProvider;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;
import java.util.HexFormat;

@Service
@RequiredArgsConstructor
public class AuthenticationService {
    private final UserMapper userMapper;
    private final UserCredentialsMapper userCredentialsMapper;
    private final PasswordEncoder passwordEncoder;


    //insert update delete 하면 무조건 앞에 @Transational 붙임
    @Transactional(rollbackFor = Exception.class) // transaction 하나의 작업 단위
    public void signup(SignupRequest signupRequest) {
        User foundUser = userMapper.findUserByNickname(signupRequest.getNickname());
        if (foundUser != null) {
            throw new BusinessException(ErrorCode.NICKNAME_DUPLICATE);
        }

        User newUser = signupRequest.toUser();
        userMapper.insert(newUser);

        UserCredentials userCredentials = signupRequest.toUserCredentials(newUser.getUserId(), passwordEncoder);
        userCredentialsMapper.insert(userCredentials);


    }
}

