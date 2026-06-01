package com.example.demo.b5.service;

import com.example.demo.b5.dto.AuthRequestDTO;
import com.example.demo.b5.dto.AuthResponseDTO;
import com.example.demo.b5.model.UserAccount;
import com.example.demo.b5.repository.UserAccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserAccountRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public ResponseEntity<AuthResponseDTO> register(AuthRequestDTO dto) {
        if (userRepository.existsByUsername(dto.username())) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body(new AuthResponseDTO("Tên tài khoản này đã tồn tại trên hệ thống QuickPay!", false));
        }

        String hashedPassword = passwordEncoder.encode(dto.password());

        UserAccount newAccount = new UserAccount(null, dto.username(), hashedPassword);
        userRepository.save(newAccount);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new AuthResponseDTO("Đăng ký tài khoản QuickPay thành công.", true));
    }

    public ResponseEntity<AuthResponseDTO> login(AuthRequestDTO dto) {
        Optional<UserAccount> userOpt = userRepository.findByUsername(dto.username());

        if (userOpt.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(new AuthResponseDTO("Tài khoản hoặc mật khẩu không chính xác!", false));
        }

        UserAccount user = userOpt.get();

        if (!passwordEncoder.matches(dto.password(), user.getPassword())) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(new AuthResponseDTO("Tài khoản hoặc mật khẩu không chính xác!", false));
        }

        return ResponseEntity
                .ok(new AuthResponseDTO("Đăng nhập vào hệ thống QuickPay thành công.", true));
    }
}