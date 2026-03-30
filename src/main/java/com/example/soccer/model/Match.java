package com.example.soccer.model;

public class Match implements SoccerEntity {
    private String homeTeam;
    private String awayTeam;
    private String score;

    public Match(String homeTeam, String awayTeam, String score) {
        if (homeTeam == null || homeTeam.isEmpty()) throw new IllegalArgumentException("Invalid home team");
        if (awayTeam == null || awayTeam.isEmpty()) throw new IllegalArgumentException("Invalid away team");
        if (score == null || score.isEmpty()) throw new IllegalArgumentException("Invalid score");

        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.score = score;
    }

    @Override
    public String getId() {
        return homeTeam + "_vs_" + awayTeam;
    }

    @Override
    public String getName() {
        return homeTeam + " vs " + awayTeam;
    }

    public String getHomeTeam() {
        return homeTeam;
    }

    public String getAwayTeam() {
        return awayTeam;
    }

    public String getScore() {
        return score;
    }
}
