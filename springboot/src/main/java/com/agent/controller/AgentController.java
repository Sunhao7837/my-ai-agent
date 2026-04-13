package com.agent.controller;

import com.agent.modules.agent.AgentEngine;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/agent")
@RequiredArgsConstructor
public class AgentController {

    private final AgentEngine agentEngine;

    @GetMapping("/chat")
    public Map<String, Object> chat(
            @RequestParam String sessionId,
            @RequestParam String message
    ) {
        String reply = agentEngine.chat(sessionId, message);

        // ✅ 关键：返回 JSON，不是字符串！
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("data", reply);
        return result;
    }
}
