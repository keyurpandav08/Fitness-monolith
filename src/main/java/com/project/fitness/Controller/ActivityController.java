package com.project.fitness.Controller;

import com.project.fitness.DTO.ActivitiesRequest;
import com.project.fitness.DTO.ActivitiesResponse;
import com.project.fitness.Entity.Activities;
import com.project.fitness.Services.Activities.ActivityServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/activities")
public class ActivityController {

    @Autowired
    private ActivityServices activityServices;

    @GetMapping("/GetAll")
    private ResponseEntity<List<ActivitiesResponse>> getactivities(){
        return ResponseEntity.ok(activityServices.GetAllActivities());
    }

    @GetMapping
    private ResponseEntity<List<ActivitiesResponse>> getusersactivity(@RequestHeader(value = "X-UID") Long uid){
        return ResponseEntity.ok(activityServices.GetActivitiesByUser(uid));
    }

    @PostMapping
    private ActivitiesResponse traceactivities(@RequestBody ActivitiesRequest mydata){
        return activityServices.TraceActivities(mydata);
    }
}