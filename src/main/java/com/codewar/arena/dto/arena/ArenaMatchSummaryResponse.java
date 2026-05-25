package com.codewar.arena.dto.arena;

import java.time.LocalDateTime;

public class ArenaMatchSummaryResponse {
    private Long id;
    private Long userId;
    private String blueStrategyName;
    private String redStrategyName;
    private String winner;
    private String endReason;
    private Integer totalTicks;
    private Integer maxTicks;
    private Integer blueScore;
    private Integer redScore;
    private Integer blueEnergy;
    private Integer redEnergy;
    private Integer blueBaseHp;
    private Integer redBaseHp;
    private Integer blueWorkers;
    private Integer blueSoldiers;
    private Integer redWorkers;
    private Integer redSoldiers;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public ArenaMatchSummaryResponse() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getBlueStrategyName() { return blueStrategyName; }
    public void setBlueStrategyName(String blueStrategyName) { this.blueStrategyName = blueStrategyName; }

    public String getRedStrategyName() { return redStrategyName; }
    public void setRedStrategyName(String redStrategyName) { this.redStrategyName = redStrategyName; }

    public String getWinner() { return winner; }
    public void setWinner(String winner) { this.winner = winner; }

    public String getEndReason() { return endReason; }
    public void setEndReason(String endReason) { this.endReason = endReason; }

    public Integer getTotalTicks() { return totalTicks; }
    public void setTotalTicks(Integer totalTicks) { this.totalTicks = totalTicks; }

    public Integer getMaxTicks() { return maxTicks; }
    public void setMaxTicks(Integer maxTicks) { this.maxTicks = maxTicks; }

    public Integer getBlueScore() { return blueScore; }
    public void setBlueScore(Integer blueScore) { this.blueScore = blueScore; }

    public Integer getRedScore() { return redScore; }
    public void setRedScore(Integer redScore) { this.redScore = redScore; }

    public Integer getBlueEnergy() { return blueEnergy; }
    public void setBlueEnergy(Integer blueEnergy) { this.blueEnergy = blueEnergy; }

    public Integer getRedEnergy() { return redEnergy; }
    public void setRedEnergy(Integer redEnergy) { this.redEnergy = redEnergy; }

    public Integer getBlueBaseHp() { return blueBaseHp; }
    public void setBlueBaseHp(Integer blueBaseHp) { this.blueBaseHp = blueBaseHp; }

    public Integer getRedBaseHp() { return redBaseHp; }
    public void setRedBaseHp(Integer redBaseHp) { this.redBaseHp = redBaseHp; }

    public Integer getBlueWorkers() { return blueWorkers; }
    public void setBlueWorkers(Integer blueWorkers) { this.blueWorkers = blueWorkers; }

    public Integer getBlueSoldiers() { return blueSoldiers; }
    public void setBlueSoldiers(Integer blueSoldiers) { this.blueSoldiers = blueSoldiers; }

    public Integer getRedWorkers() { return redWorkers; }
    public void setRedWorkers(Integer redWorkers) { this.redWorkers = redWorkers; }

    public Integer getRedSoldiers() { return redSoldiers; }
    public void setRedSoldiers(Integer redSoldiers) { this.redSoldiers = redSoldiers; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
