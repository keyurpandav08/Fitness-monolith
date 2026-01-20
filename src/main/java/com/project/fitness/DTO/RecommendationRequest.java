package com.project.fitness.DTO;

import com.project.fitness.Entity.Activities;
import com.project.fitness.Entity.Recommendation;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RecommendationRequest {
    private Long userId;
    private Long activityId;
    private String recommendations;
    private String type;
    private List<String> improvements;
    private List<String> suggestion;
    private List<String> safety;

    public static RecommendationRequest ConvertToRequest(Recommendation savedRecommendation) {
        RecommendationRequest request = new RecommendationRequest();
        request.setUserId(savedRecommendation.getUser().getId());
        request.setActivityId(savedRecommendation.getActivities().getId());
        request.setRecommendations(savedRecommendation.getRecommendations());
        request.setType(savedRecommendation.getType());
        request.setImprovements(savedRecommendation.getImprovements());
        request.setSuggestion(savedRecommendation.getSuggestion());
        request.setSafety(savedRecommendation.getSafety());
        return request;
    }

}
