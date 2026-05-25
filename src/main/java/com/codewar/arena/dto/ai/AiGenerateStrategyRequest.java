package com.codewar.arena.dto.ai;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AiGenerateStrategyRequest {
    @NotBlank(message = "Prompt cannot be blank")
    @Size(max = 2000, message = "Prompt is too long")
    private String prompt;

    @Size(max = 20000, message = "Current code is too long")
    private String currentCode;

    private String language = "javascript";
    private String mode = "generate";

    public String getPrompt() {
        return prompt;
    }

    public void setPrompt(String prompt) {
        this.prompt = prompt;
    }

    public String getCurrentCode() {
        return currentCode;
    }

    public void setCurrentCode(String currentCode) {
        this.currentCode = currentCode;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }
}
