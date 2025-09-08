package com.trumedia.nfl;

import com.trumedia.nfl.PenaltyParser.PenaltyResult;

public class PenaltyDetail
{
    private PenaltyResult result;
    private String team;
    private String type;
    private String player;
    private Integer yards;
    private String enforcedAt;
    private boolean automaticFirstDown;

    public PenaltyDetail() { }

    public PenaltyDetail(PenaltyResult result,
                         String team,
                         String type,
                         String player,
                         Integer yards,
                         String enforcedAt,
                         boolean automaticFirstDown) {
        this.result = result;
        this.team = team;
        this.type = type;
        this.player = player;
        this.yards = yards;
        this.enforcedAt = enforcedAt;
        this.automaticFirstDown = automaticFirstDown;
    }

    public PenaltyResult getResult() {
        return result;
    }

    public void setResult(PenaltyResult result) {
        this.result = result;
    }

    public String getTeam() {
        return team;
    }

    public void setTeam(String team) {
        this.team = team;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getPlayer() {
        return player;
    }

    public void setPlayer(String player) {
        this.player = player;
    }

    public Integer getYards() {
        return yards;
    }

    public void setYards(Integer yards) {
        this.yards = yards;
    }

    public String getEnforcedAt() {
        return enforcedAt;
    }

    public void setEnforcedAt(String enforcedAt) {
        this.enforcedAt = enforcedAt;
    }

    public boolean isAutomaticFirstDown() {
        return automaticFirstDown;
    }

    public void setAutomaticFirstDown(boolean automaticFirstDown) {
        this.automaticFirstDown = automaticFirstDown;
    }

    @Override
    public String toString() {
        return "PenaltyDetail{" +
                "result=" + result +
                ", team='" + team + '\'' +
                ", type='" + type + '\'' +
                ", player='" + player + '\'' +
                ", yards=" + yards +
                ", enforcedAt='" + enforcedAt + '\'' +
                ", automaticFirstDown=" + automaticFirstDown +
                '}';
    }
}