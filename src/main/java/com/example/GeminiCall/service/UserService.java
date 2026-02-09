

package com.example.GeminiCall.service;

import com.example.GeminiCall.model.UserModel;
import com.example.GeminiCall.repository.UserRepository;
import org.springframework.stereotype.Service;

@service
public class UserService {
    private final UserRepository repository;
    public UserService(UserRepository repository){
        this.repository = repository;
    }
    // Create
    public UserModel addrequest(UserModel user) {
        return repository.save(user);
    }
}