package com.example.miaosha.service;

import com.example.miaosha.model.User;
import com.example.miaosha.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.nio.charset.StandardCharsets;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User register(String username, String password, String phone) {
        User user = new User();
        user.setUsername(username);
        // 简化：直接明文存储密码（仅用于学习示例，实际项目不要这样做）
        user.setPassword(password);
        user.setPhone(phone);
        return userRepository.save(user);
    }

    public User login(String username, String password) {
        return userRepository.findByUsername(username)
                .filter(u -> u.getPassword().equals(password))
                .orElse(null);
    }

    public User findById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public void changePassword(Long userId, String oldPassword, String newPassword) {
        User user = userRepository.findById(userId).orElseThrow();
        if (!user.getPassword().equals(oldPassword)) {
            throw new IllegalArgumentException("old password incorrect");
        }
        user.setPassword(newPassword);
        userRepository.save(user);
    }

    private String encodePassword(String raw) {
        // 已不再使用加密，这里仅保留方法以防其他地方引用
        return raw;
    }
}


