package com.figmaflow.pathMatrix.controller;

import com.figmaflow.pathMatrix.model.ApiResponse;
import com.figmaflow.pathMatrix.service.ProjectDeleteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class DeleteProject {

    @Autowired
    ProjectDeleteService projectDeleteService;

    @DeleteMapping("")
    public ResponseEntity<ApiResponse> deleteProject(@RequestParam String url, @RequestParam Integer version){
        return projectDeleteService.delProject(url , version) ;
    }
}
