package com.codewar.arena.dto.arena;

public class ArenaMatchDetailResponse extends ArenaMatchSummaryResponse {
    private String blueCode;
    private String redCode;
    private String replayJson;
    private String eventLogJson;

    public String getBlueCode() { return blueCode; }
    public void setBlueCode(String blueCode) { this.blueCode = blueCode; }

    public String getRedCode() { return redCode; }
    public void setRedCode(String redCode) { this.redCode = redCode; }

    public String getReplayJson() { return replayJson; }
    public void setReplayJson(String replayJson) { this.replayJson = replayJson; }

    public String getEventLogJson() { return eventLogJson; }
    public void setEventLogJson(String eventLogJson) { this.eventLogJson = eventLogJson; }
}
