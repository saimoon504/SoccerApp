package com.example.soccerapp.model;

public class Match implements SoccerEntity {
    private String id;
    private String homeTeam;
    private String awayTeam;
    private String score;

    public Match(String homeTeam, String awayTeam, String score) {
        if (homeTeam == null || homeTeam.isEmpty()) throw new IllegalArgumentException("Home team cannot be empty");
        if (awayTeam == null || awayTeam.isEmpty()) throw new IllegalArgumentException("Away team cannot be empty");
        if (score == null || score.isEmpty()) throw new IllegalArgumentException("Score cannot be empty");
        this.id = java.util.UUID.randomUUID().toString();
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.score = score;
    }

    @Override public String getId() { return id; }
    @Override public String getName() { return homeTeam + " vs " + awayTeam; }
    public String getHomeTeam() { return homeTeam; }
    public String getAwayTeam() { return awayTeam; }
    public String getScore() { return score; }

    @Override
    public String toString() {
        return homeTeam + " vs " + awayTeam + " - " + score;
    }
}