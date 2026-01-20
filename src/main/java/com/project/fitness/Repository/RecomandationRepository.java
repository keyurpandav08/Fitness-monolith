package com.project.fitness.Repository;

import com.project.fitness.Entity.Recommendation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecomandationRepository extends JpaRepository<Recommendation, Long> {
    List<Recommendation> findByUserId(Long uid);

    List<Recommendation> findByActivitiesId(Long aid);

}