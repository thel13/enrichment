package kz.kaspi.lab.enrichmentservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EnrichedData {

    private boolean hasActiveRequest;

    private String clientStatus;
}