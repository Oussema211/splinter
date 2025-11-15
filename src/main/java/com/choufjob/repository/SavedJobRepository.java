package com.choufjob.repository;

import com.choufjob.model.SavedJob;
import com.choufjob.model.User;
import com.choufjob.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SavedJobRepository extends JpaRepository<SavedJob, Long> {
    Optional<SavedJob> findByUserAndJob(User user, Job job);
}