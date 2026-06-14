package com.figmaflow.pathMatrix.controller;

import com.figmaflow.pathMatrix.exception.FigmaProcessingException;
import com.figmaflow.pathMatrix.model.ApiResponse;
import com.figmaflow.pathMatrix.service.AddProjectToDB;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/add")
@RestController
public class AddProject {

    @Autowired
    AddProjectToDB addProjectToDB;

    @PostMapping("/url")
    public ResponseEntity<ApiResponse> addToList(@RequestBody Object urlList){

        try{
            return addProjectToDB.addUrl(urlList);
        } catch (Exception e) {
//            return ResponseEntity.notFound().build();
            throw new FigmaProcessingException("failed to add project");
        }

    }

}
