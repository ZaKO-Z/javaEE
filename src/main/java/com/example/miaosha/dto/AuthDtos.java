package com.example.miaosha.dto;

public class AuthDtos {

    public record LoginRequest(String username, String password) {}

    public record RegisterRequest(String username, String password, String phone) {}

    public record UserResponse(Long id, String username, String phone) {}
}


