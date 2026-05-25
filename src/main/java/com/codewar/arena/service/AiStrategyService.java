package com.codewar.arena.service;

import com.codewar.arena.config.AiProperties;
import com.codewar.arena.dto.ai.AiGenerateStrategyRequest;
import com.codewar.arena.dto.ai.AiGenerateStrategyResponse;
import com.codewar.arena.exception.BusinessException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.time.Duration;
import java.util.List;
import java.util.Map;

@Service
public class AiStrategyService {
    private final AiProperties aiProperties;
    private final ObjectMapper objectMapper;

    public AiStrategyService(AiProperties aiProperties, ObjectMapper objectMapper) {
        this.aiProperties = aiProperties;
        this.objectMapper = objectMapper;
    }

    public AiGenerateStrategyResponse generateStrategy(AiGenerateStrategyRequest request) {
        if (aiProperties.isMockMode() || aiProperties.getApiKey() == null || aiProperties.getApiKey().isBlank()) {
            return mockGenerate(request);
        }
        return callOpenAiCompatibleModel(request);
    }

    private AiGenerateStrategyResponse mockGenerate(AiGenerateStrategyRequest request) {
        String prompt = request.getPrompt() == null ? "" : request.getPrompt();
        String mode = request.getMode() == null ? "generate" : request.getMode();

        String name;
        String summary;
        if ("improve".equalsIgnoreCase(mode)) {
            name = "AI 优化经济进攻策略";
            summary = "该策略优先保证工人持续采集资源，在能量达到阈值后训练士兵，并让士兵集中攻击敌方基地。";
        } else if ("explain".equalsIgnoreCase(mode)) {
            name = "当前策略解释与改写";
            summary = "根据当前代码和用户需求，生成一个更清晰的 onTick(game) 策略版本。";
        } else if (prompt.contains("保守") || prompt.contains("防守")) {
            name = "保守发育进攻策略";
            summary = "该策略先积累资源，再逐步训练士兵，避免过早进攻导致兵力不足。";
        } else {
            name = "工人经济快攻策略";
            summary = "该策略让工人持续采集最近资源，资源达到阈值后训练士兵，并攻击敌方基地。";
        }

        String code = "function onTick(game) {\n" +
                "  const workers = game.myUnits({ type: \"worker\" });\n" +
                "  const resources = game.resources();\n\n" +
                "  for (const worker of workers) {\n" +
                "    if (worker.carry < worker.capacity) {\n" +
                "      const target = game.nearest(worker, resources);\n" +
                "      if (target) {\n" +
                "        worker.harvest(target);\n" +
                "      }\n" +
                "    } else {\n" +
                "      worker.deposit(game.myBase());\n" +
                "    }\n" +
                "  }\n\n" +
                "  const energy = game.myResource(\"energy\");\n" +
                "  const soldiers = game.myUnits({ type: \"soldier\" });\n\n" +
                "  if (energy >= 80 && soldiers.length < 6) {\n" +
                "    game.train(\"soldier\");\n" +
                "  }\n\n" +
                "  for (const soldier of soldiers) {\n" +
                "    soldier.attack(game.enemyBase());\n" +
                "  }\n" +
                "}";

        return new AiGenerateStrategyResponse(
                name,
                summary,
                code,
                List.of("当前版本没有侦察和防守逻辑。", "如果敌方早期进攻，基地可能缺少保护。"),
                List.of("game.myUnits", "game.resources", "game.nearest", "unit.harvest", "unit.deposit", "game.train", "unit.attack"),
                "mock-rule-based"
        );
    }

    @SuppressWarnings("unchecked")
    private AiGenerateStrategyResponse callOpenAiCompatibleModel(AiGenerateStrategyRequest request) {
        try {
            RestClient client = RestClient.builder()
                    .baseUrl(aiProperties.getBaseUrl())
                    .defaultHeader("Authorization", "Bearer " + aiProperties.getApiKey())
                    .build();

            Map<String, Object> body = Map.of(
                    "model", aiProperties.getModel(),
                    "temperature", 0.2,
                    "response_format", Map.of("type", "json_object"),
                    "messages", List.of(
                            Map.of("role", "system", "content", systemPrompt()),
                            Map.of("role", "user", "content", userPrompt(request))
                    )
            );

            String raw = client.post()
                    .uri("/chat/completions")
                    .contentType(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .body(body)
                    .retrieve()
                    .body(String.class);

            if (raw == null || raw.isBlank()) {
                throw new BusinessException("AI provider returned empty response");
            }

            JsonNode root = objectMapper.readTree(raw);
            String content = root.path("choices").path(0).path("message").path("content").asText();
            if (content == null || content.isBlank()) {
                throw new BusinessException("AI provider did not return message content");
            }

            JsonNode result = objectMapper.readTree(stripMarkdownFence(content));
            return new AiGenerateStrategyResponse(
                    textOrDefault(result, "strategyName", "AI 生成策略"),
                    textOrDefault(result, "summary", "AI 已生成新的策略代码。"),
                    textOrDefault(result, "code", fallbackCode()),
                    stringList(result.path("riskNotes")),
                    stringList(result.path("usedApis")),
                    aiProperties.getModel()
            );
        } catch (Exception ex) {
            throw new BusinessException("AI strategy generation failed: " + ex.getMessage());
        }
    }

    private String systemPrompt() {
        return "You are a strategy-code generator for CodeWar Arena. " +
                "Return JSON only, with fields: strategyName, summary, code, riskNotes, usedApis. " +
                "The code must be JavaScript and must define exactly one function: function onTick(game) { ... }. " +
                "Use only these APIs: game.myUnits({type}), game.resources(), game.nearest(origin, targets), " +
                "game.myBase(), game.enemyBase(), game.myResource('energy'), game.train('worker'), game.train('soldier'), " +
                "unit.harvest(resource), unit.deposit(game.myBase()), unit.attack(target), game.log(message). " +
                "Do not use network, file APIs, imports, eval, setTimeout, setInterval, async, await, or global objects. " +
                "Prefer concise Chinese summary and risk notes.";
    }

    private String userPrompt(AiGenerateStrategyRequest request) {
        return "用户需求：\n" + request.getPrompt() +
                "\n\n模式：" + request.getMode() +
                "\n\n当前代码：\n" + (request.getCurrentCode() == null ? "" : request.getCurrentCode());
    }

    private String stripMarkdownFence(String content) {
        String trimmed = content.trim();
        if (trimmed.startsWith("```")) {
            trimmed = trimmed.replaceFirst("^```(?:json)?", "").trim();
            if (trimmed.endsWith("```")) {
                trimmed = trimmed.substring(0, trimmed.length() - 3).trim();
            }
        }
        return trimmed;
    }

    private String textOrDefault(JsonNode node, String field, String defaultValue) {
        String value = node.path(field).asText();
        return value == null || value.isBlank() ? defaultValue : value;
    }

    private List<String> stringList(JsonNode node) {
        if (!node.isArray()) return List.of();
        java.util.ArrayList<String> values = new java.util.ArrayList<>();
        for (JsonNode item : node) {
            if (!item.asText().isBlank()) values.add(item.asText());
        }
        return values;
    }

    private String fallbackCode() {
        return "function onTick(game) {\n  game.log(\"AI did not return valid code.\");\n}";
    }
}
