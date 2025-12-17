package com.example.miaosha.dto;

public class UserDtos {

    public record ChangePasswordRequest(String oldPassword, String newPassword) {}
}


