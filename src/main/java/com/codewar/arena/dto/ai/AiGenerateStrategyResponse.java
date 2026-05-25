package com.codewar.arena.dto.ai;

import java.util.List;

public class AiGenerateStrategyResponse {
    private String strategyName;
    private String summary;
    private String code;
    private List<String> riskNotes;
    private List<String> usedApis;
    private String provider;

    public AiGenerateStrategyResponse() {
    }

    public AiGenerateStrategyResponse(String strategyName, String summary, String code, List<String> riskNotes, List<String> usedApis, String provider) {
        this.strategyName = strategyName;
        this.summary = summary;
        this.code = code;
        this.riskNotes = riskNotes;
        this.usedApis = usedApis;
        this.provider = provider;
    }

    public String getStrategyName() {
        return strategyName;
    }

    public void setStrategyName(String strategyName) {
        this.strategyName = strategyName;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public List<String> getRiskNotes() {
        return riskNotes;
    }

    public void setRiskNotes(List<String> riskNotes) {
        this.riskNotes = riskNotes;
    }

    public List<String> getUsedApis() {
        return usedApis;
    }

    public void setUsedApis(List<String> usedApis) {
        this.usedApis = usedApis;
    }

    public String getProvider() {
        return provider;
    }

    public void setProvider(String provider) {
        this.provider = provider;
    }
}
