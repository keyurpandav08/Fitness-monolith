package com.project.fitness.Services.Activities;

import com.project.fitness.DTO.ActivitiesRequest;
import com.project.fitness.DTO.ActivitiesResponse;
import com.project.fitness.Entity.Activities;
import com.project.fitness.Entity.User;
import com.project.fitness.Repository.ActivitiesRepository;
import com.project.fitness.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ActivityServicesImpl implements ActivityServices{

    @Autowired
    private ActivitiesRepository activitiesRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public List<ActivitiesResponse> GetAllActivities() {
    List<Activities> activities = activitiesRepository.findAll();
        return activities.stream().map(ActivitiesResponse::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public ActivitiesResponse TraceActivities(ActivitiesRequest mydata) {
        User user = userRepository.findById(mydata.getUserId()).orElseThrow(() -> new RuntimeException("User Not Found With id : " + mydata.getUserId()));
        Activities activities = Activities.ConvertToEntity(mydata);
        activities.setUser(user);
        Activities savedactivities = activitiesRepository.save(activities);
        return ActivitiesResponse.mapToResponse(savedactivities);
    }

    @Override
    public List<ActivitiesResponse> GetActivitiesByUser(Long uid) {
//        User user = userRepository.findById(uid).orElseThrow(() -> new RuntimeException("User Not Found With id : " + uid));
//        Activities activities = activitiesRepository.findById(uid).orElseThrow(()->new IllegalArgumentException("User Not Found With Id : "+uid));
//        List<Activities> activities = user.getActivities();
//        return activities.stream().map(val->ActivitiesResponse.mapToResponse(activities)).collect(Collectors.toList());

        List<Activities> activities = activitiesRepository.findByUserId(uid);
        return activities.stream().map(ActivitiesResponse::mapToResponse).collect(Collectors.toList());

    }

}
