package com.example.googleapi.service;

import com.example.googleapi.model.GeminiModel;
import com.example.googleapi.repository.ModelRepository;
import org.springframework.stereotype.Service;

@Service
public class ModelService {
    private final ModelRepository repository;
    
    public ModelService(ModelRepository repository){
        this.repository=repository;
    }
    
    // Create
    public GeminiModel createModel(GeminiModel model) {
        return repository.save(model);
    }
}
