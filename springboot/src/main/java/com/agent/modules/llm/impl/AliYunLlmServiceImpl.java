package com.agent.modules.llm.impl;

import cn.hutool.http.HttpRequest;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.agent.modules.llm.LlmService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class AliYunLlmServiceImpl implements LlmService {

    @Value("${llm.api-key}")
    private String apiKey;

    private static final String URL = "https://dashscope.aliyuncs.com/api/v1/services/aigc/text-generation/generation";

    @Override
    public String chat(String message) {
        try {
            JSONObject body = JSONUtil.createObj();
            body.set("model", "qwen-turbo");

            JSONObject input = JSONUtil.createObj();
            input.set("prompt", message);
            body.set("input", input);

            String resp = HttpRequest.post(URL)
                    .header("Authorization", "Bearer " + apiKey)
                    .header("Content-Type", "application/json")
                    .body(body.toString())
                    .timeout(20000)
                    .execute()
                    .body();

            JSONObject json = JSONUtil.parseObj(resp);
            return json.getJSONObject("output").getStr("text");

        } catch (Exception e) {
            e.printStackTrace();
            return "AI 暂时无法回答，请稍后再试";
        }
    }
}
