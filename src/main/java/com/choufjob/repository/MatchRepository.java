package com.choufjob.repository;

import com.choufjob.model.Match;
import com.choufjob.model.Job;
import com.choufjob.model.Worker;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MatchRepository extends JpaRepository<Match, Long> {
    Optional<Match> findByWorkerAndJob(Worker worker, Job job);
}