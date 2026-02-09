package com.example.googleapi.service;

import com.example.googleapi.model.GeminiModel;
import com.example.googleapi.repository.ModelRepository;
import org.springframework.stereotype.Service;

@Service
public class ModelService {
    private final ModelRepository repository;
    private final GeminiService geminiService;
    
    public ModelService(ModelRepository repository, GeminiService geminiService){
        this.repository=repository;
        this.geminiService=geminiService;
    }
    
    // Create
    public GeminiModel createModel(GeminiModel model) {
        // Get response from Gemini API
        String geminiResponse = geminiService.getGeminiResponse(model.getRequest());
        
        // Set the response
        model.setResponse(geminiResponse);
        
        // Save to MongoDB
        return repository.save(model);
    }
}
