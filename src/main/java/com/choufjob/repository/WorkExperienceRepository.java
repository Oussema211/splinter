package com.choufjob.repository;

import com.choufjob.model.WorkExperience;
import com.choufjob.model.Worker;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkExperienceRepository extends JpaRepository<WorkExperience, Long> {
    List<WorkExperience> findByWorker(Worker worker);
}