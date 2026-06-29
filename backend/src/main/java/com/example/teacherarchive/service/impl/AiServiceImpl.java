package com.example.teacherarchive.service.impl;

import com.example.teacherarchive.config.AiConfig;
import com.example.teacherarchive.service.AiService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class AiServiceImpl implements AiService {

    private final AiConfig aiConfig;
    private final WebClient webClient;
    private final ObjectMapper objectMapper;

    public AiServiceImpl(AiConfig aiConfig) {
        this.aiConfig = aiConfig;
        this.objectMapper = new ObjectMapper();
        this.webClient = WebClient.builder()
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .build();
    }

    @Override
    public String chat(String prompt) {
        return callApi(prompt);
    }

    @Override
    public String chatWithContext(String prompt, String context) {
        String fullPrompt = "上下文信息：\n" + context + "\n\n根据上述上下文，回答以下问题：\n" + prompt;
        return callApi(fullPrompt);
    }

    @Override
    public String generateTeacherSummary(String teacherInfo) {
        String prompt = "请根据以下教师信息，生成一份专业的教师档案摘要：\n\n" + teacherInfo + "\n\n要求：\n1. 内容简洁明了\n2. 突出教师的专业背景和研究方向\n3. 语言正式得体\n4. 字数控制在200字以内";
        return callApi(prompt);
    }

    @Override
    public String analyzeTeacherData(String data) {
        String prompt = "请分析以下教师数据，并提供有价值的洞察：\n\n" + data + "\n\n分析方向：\n1. 教师职称分布情况\n2. 学历结构分析\n3. 研究方向趋势\n4. 部门人员配置建议";
        return callApi(prompt);
    }

    private String callApi(String prompt) {
        if (aiConfig.getApiKey() == null || aiConfig.getApiKey().isEmpty()) {
            return "请先在配置文件中设置通义千文API Key，或在前端页面输入API Key。";
        }

        try {
            ObjectNode requestBody = objectMapper.createObjectNode();
            requestBody.put("model", aiConfig.getModel());
            
            ObjectNode input = objectMapper.createObjectNode();
            input.put("prompt", prompt);
            requestBody.set("input", input);
            
            ObjectNode parameters = objectMapper.createObjectNode();
            parameters.put("max_tokens", aiConfig.getMaxTokens());
            parameters.put("temperature", aiConfig.getTemperature());
            parameters.put("top_p", 0.8);
            parameters.put("top_k", 50);
            requestBody.set("parameters", parameters);

            String response = webClient.post()
                    .uri(aiConfig.getApiUrl())
                    .header("Authorization", "Bearer " + aiConfig.getApiKey())
                    .header("X-DashScope-ApiKey", aiConfig.getApiKey())
                    .bodyValue(objectMapper.writeValueAsString(requestBody))
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            if (response == null) {
                return "AI服务响应为空";
            }

            JsonNode jsonResponse = objectMapper.readTree(response);
            if (jsonResponse.has("output")) {
                JsonNode output = jsonResponse.get("output");
                if (output.has("text")) {
                    return output.get("text").asText();
                }
            }

            if (jsonResponse.has("error")) {
                JsonNode error = jsonResponse.get("error");
                return "API调用失败: " + (error.has("message") ? error.get("message").asText() : response);
            }

            return response;
        } catch (JsonProcessingException e) {
            return "JSON处理错误: " + e.getMessage();
        } catch (Exception e) {
            return "调用AI服务时发生错误: " + e.getMessage();
        }
    }
}
