package com.figmaflow.pathMatrix.controller;

import com.figmaflow.pathMatrix.model.ApiResponse;
import com.figmaflow.pathMatrix.model.Users;
import com.figmaflow.pathMatrix.service.addUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
@RequestMapping("/api/add")
@RestController
public class AddUser {

    @Autowired
    addUserService addUserService;

    @PostMapping("user")
    public ResponseEntity<ApiResponse> addUser(@RequestBody Users body){
        return addUserService.addUser(body);
    }
}
