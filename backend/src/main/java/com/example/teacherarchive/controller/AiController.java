package com.example.teacherarchive.controller;

import com.example.teacherarchive.config.AiConfig;
import com.example.teacherarchive.dto.response.Result;
import com.example.teacherarchive.service.AiService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/ai")
public class AiController {

    private final AiService aiService;
    private final AiConfig aiConfig;

    public AiController(AiService aiService, AiConfig aiConfig) {
        this.aiService = aiService;
        this.aiConfig = aiConfig;
    }

    @PostMapping("/chat")
    public Result<String> chat(@RequestBody Map<String, String> request) {
        String prompt = request.get("prompt");
        if (prompt == null || prompt.trim().isEmpty()) {
            return Result.error("请输入问题");
        }
        String response = aiService.chat(prompt);
        return Result.success(response);
    }

    @PostMapping("/chat-with-context")
    public Result<String> chatWithContext(@RequestBody Map<String, String> request) {
        String prompt = request.get("prompt");
        String context = request.get("context");
        if (prompt == null || prompt.trim().isEmpty()) {
            return Result.error("请输入问题");
        }
        String response = aiService.chatWithContext(prompt, context != null ? context : "");
        return Result.success(response);
    }

    @PostMapping("/teacher-summary")
    public Result<String> generateTeacherSummary(@RequestBody Map<String, String> request) {
        String teacherInfo = request.get("teacherInfo");
        if (teacherInfo == null || teacherInfo.trim().isEmpty()) {
            return Result.error("请提供教师信息");
        }
        String response = aiService.generateTeacherSummary(teacherInfo);
        return Result.success(response);
    }

    @PostMapping("/data-analysis")
    public Result<String> analyzeTeacherData(@RequestBody Map<String, String> request) {
        String data = request.get("data");
        if (data == null || data.trim().isEmpty()) {
            return Result.error("请提供分析数据");
        }
        String response = aiService.analyzeTeacherData(data);
        return Result.success(response);
    }

    @GetMapping("/config")
    public Result<Map<String, Object>> getConfig() {
        Map<String, Object> config = new HashMap<>();
        config.put("apiKeySet", aiConfig.getApiKey() != null && !aiConfig.getApiKey().isEmpty());
        config.put("model", aiConfig.getModel());
        config.put("maxTokens", aiConfig.getMaxTokens());
        config.put("temperature", aiConfig.getTemperature());
        return Result.success(config);
    }

    @PostMapping("/config")
    public Result<String> updateConfig(@RequestBody Map<String, String> request) {
        String apiKey = request.get("apiKey");
        if (apiKey != null && !apiKey.trim().isEmpty()) {
            aiConfig.setApiKey(apiKey.trim());
        }
        String model = request.get("model");
        if (model != null && !model.trim().isEmpty()) {
            aiConfig.setModel(model.trim());
        }
        return Result.success("配置已更新");
    }
}
