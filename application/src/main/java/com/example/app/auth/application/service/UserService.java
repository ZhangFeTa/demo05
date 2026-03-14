package com.example.app.auth.application.service;

import com.example.app.auth.application.dto.UserVO;
import com.example.app.auth.domain.entity.User;
import com.example.app.auth.domain.repository.UserRepository;
import com.example.common.exception.BizException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserVO getUserInfo(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new BizException("User not found"));
        
        // Manual mapping for now, ideally use MapStruct
        UserVO vo = new UserVO();
        vo.setId(user.getId());
        vo.setUsername(user.getUsername());
        vo.setNickname(user.getNickname());
        vo.setDeptId(user.getDeptId());
        return vo;
    }
}
