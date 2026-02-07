package kz.kaspi.lab.enrichmentservice.controller;

import kz.kaspi.lab.enrichmentservice.dto.EnrichedData;
import kz.kaspi.lab.enrichmentservice.service.RedisService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class EnrichmentController {

    private final RedisService redisService;

    @GetMapping("/enrich")
    public EnrichedData enrich(@RequestParam String clientId,
                               @RequestParam String category) {
        return redisService.getEnrichment(clientId, category);
    }
}