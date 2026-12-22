package com.gatekeeper.controller;

import com.gatekeeper.model.ApiKey;
import com.gatekeeper.repo.ApiKeyRepository;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class GatewayController {

    private final ApiKeyRepository repo;
    private final StringRedisTemplate redis;

    public GatewayController(ApiKeyRepository repo, StringRedisTemplate redis) {
        this.repo = repo;
        this.redis = redis;
    }

    @PostMapping("/keys")
    public Map<String, Object> createKey(@RequestParam(defaultValue = "10") int limit) {
        ApiKey key = new ApiKey();
        key.setKeyValue("gk_" + UUID.randomUUID().toString().replace("-", ""));
        key.setLimitPerMinute(limit);
        repo.save(key);
        return Map.of("apiKey", key.getKeyValue(), "limitPerMinute", key.getLimitPerMinute());
    }

    @GetMapping("/proxy/ping")
    public ResponseEntity<?> proxyPing(@RequestHeader(value = "X-API-Key", required = false) String apiKey) {
        if (apiKey == null || repo.findByKeyValue(apiKey).isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Invalid API key"));
        }
        ApiKey config = repo.findByKeyValue(apiKey).get();
        String redisKey = "rate:" + apiKey;
        Long count = redis.opsForValue().increment(redisKey);
        if (count != null && count == 1) {
            redis.expire(redisKey, Duration.ofMinutes(1));
        }
        if (count != null && count > config.getLimitPerMinute()) {
            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).body(Map.of("error", "Rate limit exceeded"));
        }
        return ResponseEntity.ok(Map.of("status", "ALLOWED", "requestsInWindow", count));
    }
}