package com.codewar.arena.dto.arena;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ArenaMatchCreateRequest {
    @NotBlank(message = "Blue strategy name is required.")
    @Size(max = 120, message = "Blue strategy name cannot exceed 120 characters.")
    private String blueStrategyName;

    @NotBlank(message = "Red strategy name is required.")
    @Size(max = 120, message = "Red strategy name cannot exceed 120 characters.")
    private String redStrategyName;

    @NotBlank(message = "Blue code is required.")
    private String blueCode;

    @NotBlank(message = "Red code is required.")
    private String redCode;

    @NotBlank(message = "Winner is required.")
    @Size(max = 20, message = "Winner cannot exceed 20 characters.")
    private String winner;

    @Size(max = 255, message = "End reason cannot exceed 255 characters.")
    private String endReason;

    @NotNull(message = "Total ticks is required.")
    private Integer totalTicks;

    @NotNull(message = "Max ticks is required.")
    private Integer maxTicks;

    @NotNull(message = "Blue score is required.")
    private Integer blueScore;

    @NotNull(message = "Red score is required.")
    private Integer redScore;

    @NotNull(message = "Blue energy is required.")
    private Integer blueEnergy;

    @NotNull(message = "Red energy is required.")
    private Integer redEnergy;

    @NotNull(message = "Blue base HP is required.")
    private Integer blueBaseHp;

    @NotNull(message = "Red base HP is required.")
    private Integer redBaseHp;

    @NotNull(message = "Blue workers is required.")
    private Integer blueWorkers;

    @NotNull(message = "Blue soldiers is required.")
    private Integer blueSoldiers;

    @NotNull(message = "Red workers is required.")
    private Integer redWorkers;

    @NotNull(message = "Red soldiers is required.")
    private Integer redSoldiers;

    @NotBlank(message = "Replay JSON is required.")
    private String replayJson;

    @NotBlank(message = "Event log JSON is required.")
    private String eventLogJson;

    public String getBlueStrategyName() { return blueStrategyName; }
    public void setBlueStrategyName(String blueStrategyName) { this.blueStrategyName = blueStrategyName; }

    public String getRedStrategyName() { return redStrategyName; }
    public void setRedStrategyName(String redStrategyName) { this.redStrategyName = redStrategyName; }

    public String getBlueCode() { return blueCode; }
    public void setBlueCode(String blueCode) { this.blueCode = blueCode; }

    public String getRedCode() { return redCode; }
    public void setRedCode(String redCode) { this.redCode = redCode; }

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

    public String getReplayJson() { return replayJson; }
    public void setReplayJson(String replayJson) { this.replayJson = replayJson; }

    public String getEventLogJson() { return eventLogJson; }
    public void setEventLogJson(String eventLogJson) { this.eventLogJson = eventLogJson; }
}
