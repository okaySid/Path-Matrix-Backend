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
public class AddAdminService {

    @Autowired
    AuthService authService;

    @Autowired
    UserRepo userRepo;

    private static final Logger logger = LoggerFactory.getLogger(AddAdminService.class);

    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

//    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse> addAdmin(Users admin) throws Exception{
        if(authService.getLoggedUser().getRole() != Role.ADMIN){
            logger.info("access for creating admin denied to {}", authService.getLoggedUser().getUsername());
            return ResponseEntity.status(400).body(
                    new ApiResponse(false, "Access Denied")
            );
        }

        if(userRepo.existsByUsername(admin.getUsername())){
//            return "username already exists , use a unique one ";

            return ResponseEntity.status(409).body(
                    new ApiResponse("username already exists , use a unique one ", null, false)
            );
        }

        admin.setPassword(encoder.encode(admin.getPassword()));

        admin.setRole(Role.ADMIN);
        userRepo.save(admin);

//        return "admin created successfully";
        logger.info("admin created with username {}", admin.getUsername());
        return ResponseEntity.ok(
                new ApiResponse("Admin created successfully", null, true)
        );
    }
}
