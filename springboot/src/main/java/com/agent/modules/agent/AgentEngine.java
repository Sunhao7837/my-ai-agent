package com.agent.modules.agent;

import com.agent.modules.chat.service.ChatMemoryService;
import com.agent.modules.llm.LlmService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
@RequiredArgsConstructor
public class AgentEngine {

    private final ChatMemoryService chatMemoryService;
    private final LlmService llmService;

    public String chat(String sessionId, String message) {
        chatMemoryService.save(sessionId, "用户：" + message);
        String reply;

        // 1. 时间 → 真实时间
        if (message.contains("时间") || message.contains("几点") || message.contains("现在")) {
            reply = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        }

        // 2. 天气 → 固定正常回答
        else if (message.contains("天气")) {
            reply = "当前地区：北京\n天气：阴天 16℃（AI 无法获取实时天气）";
        }

        // 3. 计算 → 只返回数字
        else if (message.contains("+") || message.contains("-") || message.contains("*") || message.contains("/")) {
            reply = llmService.chat(message + "     只返回数字结果，不要其他内容");
        }

        // 4. 普通聊天 → 正常对话
        else {
            reply = llmService.chat(message);
        }

        chatMemoryService.save(sessionId, "AI：" + reply);
        return reply;
    }
}
