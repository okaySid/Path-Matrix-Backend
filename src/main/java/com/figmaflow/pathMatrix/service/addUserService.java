package com.figmaflow.pathMatrix.service;

import com.figmaflow.pathMatrix.model.ApiResponse;
import com.figmaflow.pathMatrix.model.Role;
import com.figmaflow.pathMatrix.model.Users;
import com.figmaflow.pathMatrix.repository.UserRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class addUserService {

    @Autowired
    UserRepo userRepo;

    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);
    private static final Logger logger = LoggerFactory.getLogger(addUserService.class);

    public ResponseEntity<ApiResponse> addUser(Users body){

        if(userRepo.existsByUsername(body.getUsername())){
//            return "User Already exists, use a unique username !";
            return ResponseEntity.status(409).body(
                    new ApiResponse("User Already exists, use a unique username !", null, false)
            );
        }

        body.setRole(Role.USER);
//        User temp = repo.save(body);
        body.setPassword(encoder.encode(body.getPassword()));

        userRepo.save(body);

        if(body.getId() == null){
//            return "error while saving user";
            return ResponseEntity.status(409).body(
                    new ApiResponse("Error while saving user", null, false)
            );
        }

//        return "user saved successfully";
        logger.info("created new user : {}", body.getUsername());
        return ResponseEntity.ok(
                new ApiResponse("User saved successfully", null, true)
        );
    }

}
