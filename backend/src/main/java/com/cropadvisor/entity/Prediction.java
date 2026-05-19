package com.cropadvisor.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "crop_predictions")
public class Prediction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    private String location;
    private double temperature;
    private double humidity;
    private double rainfall;
    private double soilMoisture;
    private String soilType;

    private String recommendedCrop;
    private String predictedYield;
    private String fertilizerSuggestion;
    private String irrigationRecommendation;
    
    private String droughtRisk;
    private String floodRisk;
    private String pestRisk;

    private LocalDateTime createdAt = LocalDateTime.now();

    public Prediction() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public double getTemperature() { return temperature; }
    public void setTemperature(double temperature) { this.temperature = temperature; }
    public double getHumidity() { return humidity; }
    public void setHumidity(double humidity) { this.humidity = humidity; }
    public double getRainfall() { return rainfall; }
    public void setRainfall(double rainfall) { this.rainfall = rainfall; }
    public double getSoilMoisture() { return soilMoisture; }
    public void setSoilMoisture(double soilMoisture) { this.soilMoisture = soilMoisture; }
    public String getSoilType() { return soilType; }
    public void setSoilType(String soilType) { this.soilType = soilType; }
    public String getRecommendedCrop() { return recommendedCrop; }
    public void setRecommendedCrop(String recommendedCrop) { this.recommendedCrop = recommendedCrop; }
    public String getPredictedYield() { return predictedYield; }
    public void setPredictedYield(String predictedYield) { this.predictedYield = predictedYield; }
    public String getFertilizerSuggestion() { return fertilizerSuggestion; }
    public void setFertilizerSuggestion(String fertilizerSuggestion) { this.fertilizerSuggestion = fertilizerSuggestion; }
    public String getIrrigationRecommendation() { return irrigationRecommendation; }
    public void setIrrigationRecommendation(String irrigationRecommendation) { this.irrigationRecommendation = irrigationRecommendation; }
    public String getDroughtRisk() { return droughtRisk; }
    public void setDroughtRisk(String droughtRisk) { this.droughtRisk = droughtRisk; }
    public String getFloodRisk() { return floodRisk; }
    public void setFloodRisk(String floodRisk) { this.floodRisk = floodRisk; }
    public String getPestRisk() { return pestRisk; }
    public void setPestRisk(String pestRisk) { this.pestRisk = pestRisk; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
