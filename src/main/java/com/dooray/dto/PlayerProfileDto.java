package com.dooray.dto;

import com.dooray.RecentPlayDto;

import java.sql.Timestamp;
import java.util.List;


public class PlayerProfileDto {
    private int playerId;
    private String nickname;
    private String email;
    private String country;
    private Timestamp joinedAt;
    private List<RecentPlayDto> recentPlays;


    public PlayerProfileDto(int playerId, String nickname, String email, String country, Timestamp joinedAt) {
        this.playerId = playerId;
        this.nickname = nickname;
        this.email = email;
        this.country = country;
        this.joinedAt = joinedAt;
    }


    public int getPlayerId() {
        return playerId;
    }

    public String getNickname() {
        return nickname;
    }

    public String getEmail() {
        return email;
    }

    public String getCountry() {
        return country;
    }

    public Timestamp getJoinedAt() {
        return joinedAt;
    }

    public List<RecentPlayDto> getRecentPlays() {
        return recentPlays;
    }

    public void setRecentPlays(List<RecentPlayDto> recentPlays) {
        this.recentPlays = recentPlays;
    }
}