package com.agent.modules.chat.service;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import java.util.concurrent.TimeUnit;

@Service
public class ChatMemoryService {

    private final StringRedisTemplate redisTemplate;

    public ChatMemoryService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    // 方法名必须是 save！！！
    public void save(String sessionId, String message) {
        redisTemplate.opsForValue().append("chat:" + sessionId, message + "\n");
        redisTemplate.expire("chat:" + sessionId, 1, TimeUnit.DAYS);
    }

    public String getHistory(String sessionId) {
        return redisTemplate.opsForValue().get("chat:" + sessionId);
    }
}
