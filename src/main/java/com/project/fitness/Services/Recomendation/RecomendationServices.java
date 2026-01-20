package com.project.fitness.Services.Recomendation;

import com.project.fitness.DTO.RecommendationRequest;

import java.util.List;

public interface RecomendationServices {
    RecommendationRequest GenerateRecomandation(RecommendationRequest request);

    List<RecommendationRequest> GetRecommendationByUserId(Long uid);

    List<RecommendationRequest> GetRecommendationByActivityId(Long aid);
}
