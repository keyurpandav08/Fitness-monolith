package com.project.fitness.Repository;

import com.project.fitness.Entity.Activities;
import com.project.fitness.Entity.Recommendation;
import com.project.fitness.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ActivitiesRepository extends JpaRepository<Activities, Long> {
    List<Activities> findByUserId(Long uid);

}