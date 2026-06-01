package com.example.demo.b5.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AuthRequestDTO(
        @NotBlank(message = "Tài khoản không được để trống")
        @Size(min = 4, max = 20, message = "Tài khoản phải từ 4 đến 20 ký tự")
        String username,

        @NotBlank(message = "Mật khẩu không được để trống")
        @Size(min = 6, message = "Mật khẩu phải chứa ít nhất 6 ký tự")
        String password
) {
}