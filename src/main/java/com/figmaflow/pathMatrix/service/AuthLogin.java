package com.figmaflow.pathMatrix.service;

import com.figmaflow.pathMatrix.model.ApiResponse;
import com.figmaflow.pathMatrix.repository.UserRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuthLogin {

    @Autowired
    UserRepo userRepo;
    @Autowired
    AuthService authService;

    LocalDateTime now = LocalDateTime.now();

    private static final Logger logger = LoggerFactory.getLogger(AuthLogin.class);

    public ResponseEntity<ApiResponse> login(){

        String username = authService.getLoggedUser().getUsername();
        if(userRepo.existsByUsername(username)){
//            return "Login successfully";
            logger.info("{} logged in at {}", username , now);
            return ResponseEntity.ok(
                    new ApiResponse(true, "Login successfully")
            );
        }
//        return "username does not exist";
        return ResponseEntity.status(404).body(new ApiResponse(false, "User not found"));
    }
}
