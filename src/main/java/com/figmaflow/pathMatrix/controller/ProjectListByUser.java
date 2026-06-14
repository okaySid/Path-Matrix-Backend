package com.figmaflow.pathMatrix.controller;

import com.figmaflow.pathMatrix.model.ApiResponse;
import com.figmaflow.pathMatrix.service.UserProjectList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RestController
@RequestMapping("/api")
public class ProjectListByUser {

    @Autowired
    UserProjectList userProjectList;

    @GetMapping("/user/project")
    public ResponseEntity<ApiResponse> projectList(){
        return userProjectList.project()   ;
    }

}
