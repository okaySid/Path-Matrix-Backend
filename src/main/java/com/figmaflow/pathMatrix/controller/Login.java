package com.figmaflow.pathMatrix.controller;

import com.figmaflow.pathMatrix.model.ApiResponse;
import com.figmaflow.pathMatrix.service.AuthLogin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin
public class Login {

    @Autowired
    AuthLogin authLogin;

    @PostMapping("/auth/login")
    public ResponseEntity<ApiResponse> authLogin(){
        return authLogin.login();
    }
}
