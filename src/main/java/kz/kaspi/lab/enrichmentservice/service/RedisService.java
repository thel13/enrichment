package kz.kaspi.lab.enrichmentservice.service;

import kz.kaspi.lab.enrichmentservice.dto.EnrichedData;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class RedisService {

    private final StringRedisTemplate redisTemplate;

    public EnrichedData getEnrichment(String clientId, String category) {

        String key = "active_request:" + clientId + ":" + category;

        String value = redisTemplate.opsForValue().get(key);
        boolean hasActive = (value != null);

        log.info("Проверка Redis для клиента {}: найдено={}", clientId, hasActive);

        return new EnrichedData(hasActive, "NORMAL_STATUS");
    }
}