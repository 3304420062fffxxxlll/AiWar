package com.codewar.arena.dto.strategy;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class StrategyCreateRequest {
    @NotBlank(message = "Strategy name is required.")
    @Size(max = 80, message = "Strategy name cannot exceed 80 characters.")
    private String name;

    @Size(max = 500, message = "Description cannot exceed 500 characters.")
    private String description;

    @Size(max = 30, message = "Language cannot exceed 30 characters.")
    private String language = "javascript";

    @NotBlank(message = "Strategy code is required.")
    private String code;

    private Boolean isDefault = false;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Boolean getIsDefault() {
        return isDefault;
    }

    public void setIsDefault(Boolean isDefault) {
        this.isDefault = isDefault;
    }
}
