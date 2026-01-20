package com.project.fitness.Services.Activities;

import com.project.fitness.DTO.ActivitiesRequest;
import com.project.fitness.DTO.ActivitiesResponse;

import java.util.List;


public interface ActivityServices {
    List<ActivitiesResponse> GetAllActivities();

    ActivitiesResponse TraceActivities(ActivitiesRequest mydata);

    List<ActivitiesResponse> GetActivitiesByUser(Long uid);
}
