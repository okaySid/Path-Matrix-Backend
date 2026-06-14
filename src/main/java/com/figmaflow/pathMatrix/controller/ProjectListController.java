package com.figmaflow.pathMatrix.controller;


import com.figmaflow.pathMatrix.model.ApiResponse;
import com.figmaflow.pathMatrix.service.listService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/get")
@CrossOrigin
public class ProjectListController {

    @Autowired
    listService service;

    @GetMapping("/project")
    public ResponseEntity<ApiResponse> projectList(){
        return service.listProject();
    }
}
