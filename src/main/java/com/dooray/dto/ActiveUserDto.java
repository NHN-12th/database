package com.dooray.dto;


import java.sql.Timestamp;


public class ActiveUserDto {
    private int playerId;
    private String nickname;
    private int totalGames;
    private Timestamp firstPlay;
    private Timestamp lastPlay;


    public ActiveUserDto(int playerId, String nickname, int totalGames, Timestamp firstPlay, Timestamp lastPlay) {
        this.playerId = playerId;
        this.nickname = nickname;
        this.totalGames = totalGames;
        this.firstPlay = firstPlay;
        this.lastPlay = lastPlay;
    }


    public int getPlayerId() {
        return playerId;
    }

    public String getNickname() {
        return nickname;
    }

    public int getTotalGames() {
        return totalGames;
    }

    public Timestamp getFirstPlay() {
        return firstPlay;
    }

    public Timestamp getLastPlay() {
        return lastPlay;
    }
}