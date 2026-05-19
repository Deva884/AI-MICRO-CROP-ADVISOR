package com.cropadvisor.service;

import com.cropadvisor.dto.PredictionRequest;
import com.cropadvisor.entity.Prediction;
import com.cropadvisor.entity.User;
import com.cropadvisor.repository.PredictionRepository;
import com.cropadvisor.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AiRecommendationService {

    @Autowired
    private PredictionRepository predictionRepository;

    @Autowired
    private UserRepository userRepository;

    public Prediction getPrediction(PredictionRequest request) {

        Prediction prediction = new Prediction();

        // Safe user handling
        if (request.getUserId() != null) {
            Optional<User> userOpt = userRepository.findById(request.getUserId());
            userOpt.ifPresent(prediction::setUser);
        }

        prediction.setLocation(request.getLocation());
        prediction.setTemperature(request.getTemperature());
        prediction.setHumidity(request.getHumidity());
        prediction.setRainfall(request.getRainfall());
        prediction.setSoilMoisture(request.getSoilMoisture());
        prediction.setSoilType(request.getSoilType());

        // Default values
        String crop = "Wheat";
        String yield = "3.5 tons/hectare";
        String fertilizer = "NPK 10-26-26";
        String irrigation = "Moderate watering every 3 days";
        String droughtRisk = "Low";
        String floodRisk = "Low";
        String pestRisk = "Medium";

        if (request.getTemperature() > 30 && request.getRainfall() < 50) {
            crop = "Millet";
            droughtRisk = "High";
            irrigation = "Frequent watering via drip irrigation";
        } else if (request.getRainfall() > 200) {
            crop = "Rice";
            floodRisk = "High";
            irrigation = "Ensure proper drainage";
        } else if ("Black".equalsIgnoreCase(request.getSoilType())) {
            crop = "Cotton";
            yield = "2.8 tons/hectare";
            fertilizer = "Urea and DAP";
            pestRisk = "High";
        } else if (request.getTemperature() >= 20 && request.getTemperature() <= 30 && request.getHumidity() > 60) {
            crop = "Sugarcane";
            yield = "70 tons/hectare";
        }

        prediction.setRecommendedCrop(crop);
        prediction.setPredictedYield(yield);
        prediction.setFertilizerSuggestion(fertilizer);
        prediction.setIrrigationRecommendation(irrigation);
        prediction.setDroughtRisk(droughtRisk);
        prediction.setFloodRisk(floodRisk);
        prediction.setPestRisk(pestRisk);

        return predictionRepository.save(prediction);
    }

    public List<Prediction> getUserHistory(Long userId) {
        return predictionRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }
}
