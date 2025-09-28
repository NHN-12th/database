package com.dooray.dto;

public class PlayerRankingDto {
    private int playerId;
    private String nickname;
    private int maxScore;
    private double avgScore;


    public PlayerRankingDto(int playerId, String nickname, int maxScore, double avgScore) {
        this.playerId = playerId;
        this.nickname = nickname;
        this.maxScore = maxScore;
        this.avgScore = avgScore;
    }


    public int getPlayerId() {
        return playerId;
    }

    public String getNickname() {
        return nickname;
    }

    public int getMaxScore() {
        return maxScore;
    }

    public double getAvgScore() {
        return avgScore;
    }
}
