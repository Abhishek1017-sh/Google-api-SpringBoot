package com.example.googleapi.repository;

import com.example.googleapi.model.GeminiModel;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ModelRepository extends MongoRepository<GeminiModel,String> {
}
