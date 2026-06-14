package com.figmaflow.pathMatrix.service;

import com.figmaflow.pathMatrix.model.UserPrincipal;
import com.figmaflow.pathMatrix.model.Users;
import com.figmaflow.pathMatrix.repository.UserRepo;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailService implements UserDetailsService {

    @Autowired
    private UserRepo repo;

    @Override
    public UserDetails loadUserByUsername(@NonNull String username) throws UsernameNotFoundException {

//        System.out.println("========================================");
        Users users = repo.findByUsername(username);
//        System.out.println(user);
//        System.out.println("========================================");
//        if(user == null){
//            System.out.println("user not found");
//            throw new UsernameNotFoundException("user not found");
//        }

        return new UserPrincipal(users);
    }
}
