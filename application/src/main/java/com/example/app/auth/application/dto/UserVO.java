package com.example.app.auth.application.dto;

import lombok.Data;

@Data
public class UserVO {
    private Long id;
    private String username;
    private String nickname;
    private Long deptId;
}
