package com.codewar.arena.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.LocalDateTime;

@TableName("arena_matches")
public class ArenaMatch {
    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("user_id")
    private Long userId;

    @TableField("blue_strategy_name")
    private String blueStrategyName;

    @TableField("red_strategy_name")
    private String redStrategyName;

    @TableField("blue_code")
    private String blueCode;

    @TableField("red_code")
    private String redCode;

    private String winner;

    @TableField("end_reason")
    private String endReason;

    @TableField("total_ticks")
    private Integer totalTicks;

    @TableField("max_ticks")
    private Integer maxTicks;

    @TableField("blue_score")
    private Integer blueScore;

    @TableField("red_score")
    private Integer redScore;

    @TableField("blue_energy")
    private Integer blueEnergy;

    @TableField("red_energy")
    private Integer redEnergy;

    @TableField("blue_base_hp")
    private Integer blueBaseHp;

    @TableField("red_base_hp")
    private Integer redBaseHp;

    @TableField("blue_workers")
    private Integer blueWorkers;

    @TableField("blue_soldiers")
    private Integer blueSoldiers;

    @TableField("red_workers")
    private Integer redWorkers;

    @TableField("red_soldiers")
    private Integer redSoldiers;

    @TableField("replay_json")
    private String replayJson;

    @TableField("event_log_json")
    private String eventLogJson;

    @TableField("created_at")
    private LocalDateTime createdAt;

    @TableField("updated_at")
    private LocalDateTime updatedAt;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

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

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
