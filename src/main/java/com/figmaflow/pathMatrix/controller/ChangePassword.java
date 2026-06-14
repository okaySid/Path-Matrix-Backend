package com.figmaflow.pathMatrix.controller;

import com.figmaflow.pathMatrix.model.ApiResponse;
import com.figmaflow.pathMatrix.service.PasswordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ChangePassword {

    @Autowired
    PasswordService passwordService;

    @PostMapping("/update/password")
    public ResponseEntity<ApiResponse> password(@RequestBody Object Password){
        return passwordService.updatePassword(Password);
    }
}
