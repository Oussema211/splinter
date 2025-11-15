package com.choufjob.service;

import com.choufjob.dto.savedjob.SaveJobRequest;
import com.choufjob.dto.savedjob.SavedJobResponse;
import java.util.List;

public interface SavedJobService {
    SavedJobResponse saveJob(SaveJobRequest request);
    List<SavedJobResponse> listSavedJobs();
}