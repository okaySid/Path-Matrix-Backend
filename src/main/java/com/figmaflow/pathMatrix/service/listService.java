package com.figmaflow.pathMatrix.service;

import com.figmaflow.pathMatrix.model.ApiResponse;
import com.figmaflow.pathMatrix.repository.VersionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class listService {

    @Autowired
    VersionRepo versionRepo;

    @Autowired
    SQLToObject sqlToObject;


    public ResponseEntity<ApiResponse> listProject(){
        List<Object[]> rows = versionRepo.getAllList();

//        return sqlToObject.convert(rows);
        return ResponseEntity.ok(
          new ApiResponse("All projects", sqlToObject.convert(rows), true)
        );

    }
}
