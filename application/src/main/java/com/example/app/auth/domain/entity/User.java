package com.example.app.auth.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.example.common.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_user")
public class User extends BaseEntity {
    private String username;
    private String password;
    private String nickname;
    private Long deptId;
    private Integer status;
}
