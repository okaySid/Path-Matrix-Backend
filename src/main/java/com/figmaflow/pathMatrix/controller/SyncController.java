package com.figmaflow.pathMatrix.controller;


import com.figmaflow.pathMatrix.exception.FigmaProcessingException;
import com.figmaflow.pathMatrix.model.ApiResponse;
import com.figmaflow.pathMatrix.service.SyncService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api")
@RestController
public class SyncController {

    @Autowired
    SyncService syncService;

    @PostMapping("/sync")
    public ResponseEntity<ApiResponse> sync(@RequestParam String url){

        try{
            return syncService.updateVersion(url);
        } catch (Exception e) {
//            return "some error " + e;
//            return ResponseEntity.notFound().build();
            throw new FigmaProcessingException("Failed to sync try again after sometime");
        }

    }
}
