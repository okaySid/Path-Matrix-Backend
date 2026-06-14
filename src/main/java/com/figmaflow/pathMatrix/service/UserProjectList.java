package com.figmaflow.pathMatrix.service;

import com.figmaflow.pathMatrix.model.ApiResponse;
import com.figmaflow.pathMatrix.model.Role;
import com.figmaflow.pathMatrix.model.Users;
import com.figmaflow.pathMatrix.repository.VersionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserProjectList {

    @Autowired
    VersionRepo versionRepo;

    @Autowired
    SQLToObject sqlToObject;

    @Autowired
    AuthService authService;

    @Autowired
    listService listService;

    public ResponseEntity<ApiResponse> project(){
        Users users = authService.getLoggedUser();

        if(users.getRole().equals(Role.ADMIN)){
//            return listService.listProject();
            List<Object[]> rows = versionRepo.getAllList();

//        return sqlToObject.convert(rows);
            return ResponseEntity.ok(
                    new ApiResponse("Projects accessed by ADMIN", sqlToObject.convert(rows), true)
            );
//            return ResponseEntity.ok(
//                    new ApiResponse("Projects accessed by ADMIN", listService.listProject() , true)
//            );

        }

        List<Object[]> rows =  versionRepo.findByCreatedByUsername(users.getUsername());
//        return sqlToObject.convert(rows);
        return ResponseEntity.ok(
                new ApiResponse("Projects accessed by USER", sqlToObject.convert(rows) , true)
        );

    }
}
