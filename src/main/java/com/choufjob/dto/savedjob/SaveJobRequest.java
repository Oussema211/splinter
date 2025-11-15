package com.choufjob.dto.savedjob;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SaveJobRequest {
    @NotNull
    private Long jobId;
}