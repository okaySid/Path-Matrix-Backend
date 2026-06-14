package com.figmaflow.pathMatrix.controller;

import com.figmaflow.pathMatrix.model.ApiResponse;
import com.figmaflow.pathMatrix.model.Users;
import com.figmaflow.pathMatrix.service.AddAdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class AddAdmin {

    @Autowired
    AddAdminService addAdminService;

    @PostMapping("/add/admin")
    public ResponseEntity<ApiResponse> addAdmin(@RequestBody Users admin) throws Exception{
        return addAdminService.addAdmin(admin);

    }
}
