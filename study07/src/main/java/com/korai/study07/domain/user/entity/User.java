package com.korai.study07.domain.user.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    private int userId;
    private String email;
    private boolean emailVerified;
    private String nickname;
    private String status; // ACTIVE(정상), SUSPENDED(정지), WITHDRAWN(탈퇴)
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

//    private UserCredentials userCredentials;
//    private List<UserRoles> userRoles; // 여러개를 가질 수 있기 때문에 (admin, user 권한을 가질 수 있기 때문에 )
}
