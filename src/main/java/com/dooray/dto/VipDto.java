package com.dooray.dto;

public class VipDto {
    private int playerId;
    private String nickname;
    private int totalAmount;
    private int txCount;


    public VipDto(int playerId, String nickname, int totalAmount, int txCount) {
        this.playerId = playerId;
        this.nickname = nickname;
        this.totalAmount = totalAmount;
        this.txCount = txCount;
    }

    public int getPlayerId() {
        return playerId;
    }

    public String getNickname() {
        return nickname;
    }

    public int getTotalAmount() {
        return totalAmount;
    }

    public int getTxCount() {
        return txCount;
    }
}