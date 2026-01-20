package com.project.fitness.Services.Recomendation;

import com.project.fitness.DTO.RecommendationRequest;
import com.project.fitness.Entity.Activities;
import com.project.fitness.Entity.Recommendation;
import com.project.fitness.Entity.User;
import com.project.fitness.Repository.ActivitiesRepository;
import com.project.fitness.Repository.RecomandationRepository;
import com.project.fitness.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RecomendationServicesImpl implements RecomendationServices{

    @Autowired
    private RecomandationRepository recomandationRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ActivitiesRepository activitiesRepository;

    @Override
    public RecommendationRequest GenerateRecomandation(RecommendationRequest request) {
        User user = userRepository.findById(request.getUserId()).orElseThrow(()->new IllegalArgumentException("No User Found With Id : "+request.getUserId()));
        Activities activities = activitiesRepository.findById(request.getActivityId()).orElseThrow(()->new IllegalArgumentException("Activity No Found with ActivityId : "+request.getActivityId()));

        Recommendation recommendation = Recommendation.builder()
                .user(user)
                .activities(activities)
                .improvements(request.getImprovements())
                .safety(request.getSafety())
                .suggestion(request.getSuggestion())
                .type(request.getType())
                .recommendations(request.getRecommendations())
                .build();
                Recommendation savedRecommendation = recomandationRepository.save(recommendation);
        return  RecommendationRequest.ConvertToRequest(savedRecommendation);

    }

    @Override
    public List<RecommendationRequest> GetRecommendationByUserId(Long uid) {
        List<Recommendation> recommendation = recomandationRepository.findByUserId(uid);
        return recommendation.stream().map(RecommendationRequest::ConvertToRequest).collect(Collectors.toList());
    }

    @Override
    public List<RecommendationRequest> GetRecommendationByActivityId(Long aid) {
        List<Recommendation> recs = recomandationRepository.findByActivitiesId(aid);
        return recs.stream().map(RecommendationRequest::ConvertToRequest).collect(Collectors.toList());
    }

}
