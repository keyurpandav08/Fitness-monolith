package com.project.fitness.DTO;

import com.project.fitness.Entity.Activities;
import com.project.fitness.Entity.User;
import com.project.fitness.Enums.Activity_Type;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Objects;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ActivitiesResponse {

    private Long id;
    private Long user_id;
    private Activity_Type type;
    private Map<String, Object> additional_matrics;
    private Integer duration;
    private Integer calories_burned;
    private LocalDateTime start_time;
    private LocalDateTime created_at;
    private LocalDateTime updated_at;

    public static ActivitiesResponse mapToResponse(Activities savedactivities) {
        ActivitiesResponse response = new ActivitiesResponse();
        response.setId(savedactivities.getId());
        response.setUser_id(savedactivities.getUser().getId());
        response.setType(savedactivities.getType());
        response.setAdditional_matrics(savedactivities.getAdditional_matrics());
        response.setCalories_burned(savedactivities.getCalories_burned());
        response.setDuration(savedactivities.getDuration());
        response.setStart_time(savedactivities.getStart_time());
        response.setUpdated_at(savedactivities.getUpdated_at());
        response.setCreated_at(savedactivities.getCreated_at());
        return response;
    }

}
