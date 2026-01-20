package com.project.fitness.Entity;

import com.project.fitness.DTO.ActivitiesRequest;
import com.project.fitness.Enums.Activity_Type;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Activities {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Long id;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "json")
    private Map<String, Object> additional_matrics;


    private Integer calories_burned;

    @Enumerated(EnumType.STRING)
    private Activity_Type type;

    private Integer duration;

    @CreationTimestamp
    private LocalDateTime created_at;

    @CreationTimestamp
    private LocalDateTime start_time;

    @UpdateTimestamp
    private LocalDateTime updated_at;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @OneToMany(mappedBy = "activities", cascade = CascadeType.ALL)
    private List<Recommendation> recommendations;


    public static Activities ConvertToEntity(ActivitiesRequest activities) {
        Activities activity = new Activities();
        activity.setType(activities.getType());
        activity.setAdditional_matrics(activities.getAdditionalMetrics());
        activity.setDuration(activities.getDuration());
        activity.setCalories_burned(activities.getCaloriesBurned());
        activity.setStart_time(activities.getStartTime());
        return activity;
    }
}
