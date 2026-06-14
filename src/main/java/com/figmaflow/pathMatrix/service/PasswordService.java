package com.figmaflow.pathMatrix.service;

import com.figmaflow.pathMatrix.model.ApiResponse;
import com.figmaflow.pathMatrix.model.Users;
import com.figmaflow.pathMatrix.repository.UserRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

@Service
public class PasswordService {
    @Autowired
    AuthService authService;

    @Autowired
    UserRepo userRepo;

    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    LocalDateTime now = LocalDateTime.now();

    private static final Logger logger = LoggerFactory.getLogger(PasswordService.class);

    public ResponseEntity<ApiResponse> updatePassword(Object password ){

        Map<String, String> map = (Map<String, String>) password;

        String currentPassword = map.get("currentPassword");
        String newPassword = map.get("newPassword");

        if(currentPassword.equals(newPassword)){
            return ResponseEntity.status(409).body(
                    new ApiResponse(false, "New password cannot be same as old password")
            );
        }

        Users users = authService.getLoggedUser();

        System.out.println(currentPassword);
        System.out.println(newPassword);
        System.out.println(authService.getLoggedUser().getPassword());
        System.out.println(encoder.matches(currentPassword, authService.getLoggedUser().getPassword()));


        if(encoder.matches(currentPassword, users.getPassword())){
            users.setPassword(encoder.encode(newPassword));
            userRepo.save(users);
            logger.info("{} updated their password at {}", users.getUsername(), now);
            return ResponseEntity.ok(
                    new ApiResponse(true, "Password updated")
            );
        }
        else {
            return ResponseEntity.status(409).body(
                    new ApiResponse(false, "Password did not match")
            );
        }

    }
}
