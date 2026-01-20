package com.project.fitness.Controller;

import com.project.fitness.DTO.RecommendationRequest;
import com.project.fitness.Entity.Recommendation;
import com.project.fitness.Services.Recomendation.RecomendationServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recommendations")
public class RecommendationController {
    @Autowired
    private RecomendationServices recomendationServices;

    @PostMapping
    private ResponseEntity<RecommendationRequest> Createrecomendations(@RequestBody RecommendationRequest request){
        return ResponseEntity.ok(recomendationServices.GenerateRecomandation(request));
    }

    @GetMapping("/User")
    private List<RecommendationRequest> GetRecommendationByUser(@RequestHeader(value = "X-UID") Long Uid){
        return recomendationServices.GetRecommendationByUserId(Uid);
    }

    @GetMapping("/Activity")
    private List<RecommendationRequest> GetRecommendationByActivity(@RequestHeader(value = "X-ActivityID") Long Aid){
        return recomendationServices.GetRecommendationByActivityId(Aid);
    }
}
