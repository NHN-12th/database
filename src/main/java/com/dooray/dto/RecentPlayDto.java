package com.dooray;


import java.sql.Timestamp;


public class RecentPlayDto {
    private int playHistoryId;
    private String gameTitle;
    private Timestamp startedAt;
    private Timestamp endedAt;
    private long playSeconds;
    private Integer score; // nullable
    private String result; // nullable


    public RecentPlayDto(int playHistoryId, String gameTitle, Timestamp startedAt, Timestamp endedAt, long playSeconds, Integer score, String result) {
        this.playHistoryId = playHistoryId;
        this.gameTitle = gameTitle;
        this.startedAt = startedAt;
        this.endedAt = endedAt;
        this.playSeconds = playSeconds;
        this.score = score == 0 ? null : score; // if DB returns 0 and it's absent, caller should handle
        this.result = result;
    }


    public int getPlayHistoryId() {
        return playHistoryId;
    }

    public String getGameTitle() {
        return gameTitle;
    }

    public Timestamp getStartedAt() {
        return startedAt;
    }

    public Timestamp getEndedAt() {
        return endedAt;
    }

    public long getPlaySeconds() {
        return playSeconds;
    }

    public Integer getScore() {
        return score;
    }

    public String getResult() {
        return result;
    }
}