package com.example.app.auth.presentation;

import com.example.app.auth.application.dto.UserVO;
import com.example.app.auth.application.service.UserService;
import com.example.common.api.R;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/{id}")
    public R<UserVO> getUser(@PathVariable Long id) {
        return R.ok(userService.getUserInfo(id));
    }
}
