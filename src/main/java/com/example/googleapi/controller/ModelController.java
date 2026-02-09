package com.example.googleapi.controller;

import com.example.googleapi.model.GeminiModel;
import com.example.googleapi.service.ModelService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/models")
public class ModelController {
    
    private final ModelService modelService;
    
    public ModelController(ModelService modelService) {
        this.modelService = modelService;
    }
    
    // Create - POST
    @PostMapping
    public ResponseEntity<GeminiModel> createModel(@RequestBody GeminiModel model) {
        GeminiModel createdModel = modelService.createModel(model);
        return new ResponseEntity<>(createdModel, HttpStatus.CREATED);
    }
}
