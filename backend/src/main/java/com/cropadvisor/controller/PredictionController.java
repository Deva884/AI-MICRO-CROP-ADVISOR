package com.cropadvisor.controller;

import com.cropadvisor.dto.PredictionRequest;
import com.cropadvisor.entity.Prediction;
import com.cropadvisor.service.AiRecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/predictions")
@CrossOrigin(origins = "http://127.0.0.1:5501", allowedHeaders = "*")

public class PredictionController {

    @Autowired
    private AiRecommendationService aiRecommendationService;


    @PostMapping("/predict")
    public ResponseEntity<?> makePrediction(@RequestBody PredictionRequest request) {
        try {
            Prediction prediction = aiRecommendationService.getPrediction(request);
            return ResponseEntity.ok(prediction);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Error generating prediction: " + e.getMessage());
        }
    }

    @GetMapping("/history/{userId}")
    public ResponseEntity<?> getHistory(@PathVariable Long userId) {
        try {
            List<Prediction> history = aiRecommendationService.getUserHistory(userId);
            return ResponseEntity.ok(history);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching history: " + e.getMessage());
        }
    }
}
