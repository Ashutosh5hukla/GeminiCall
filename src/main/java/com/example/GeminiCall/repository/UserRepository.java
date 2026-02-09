package com.example.GeminiCall.repository;

import com.example.GeminiCall.model.UserModel;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends
        MongoRepository<UserModel, String> {

}