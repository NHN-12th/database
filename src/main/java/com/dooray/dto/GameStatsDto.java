package com.dooray.dto;

public class GameStatsDto {
    private int gameId;
    private String title;
    private double avgScore;
    private int maxScore;

    public GameStatsDto(int gameId, String title, double avgScore, int maxScore) {
        this.gameId = gameId;
        this.title = title;
        this.avgScore = avgScore;
        this.maxScore = maxScore;
    }

    public int getGameId() {
        return gameId;
    }

    public String getTitle() {
        return title;
    }

    public double getAvgScore() {
        return avgScore;
    }

    public int getMaxScore() {
        return maxScore;
    }
}