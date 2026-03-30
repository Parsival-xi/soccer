package com.example.soccer.model;

public class Player implements SoccerEntity {
    private String name;
    private String position;
    private String team;

    public Player(String name, String position, String team) {
        if (name == null || name.isEmpty()) throw new IllegalArgumentException("Invalid player name");
        if (position == null || position.isEmpty()) throw new IllegalArgumentException("Invalid position");
        if (team == null || team.isEmpty()) throw new IllegalArgumentException("Invalid team");

        this.name = name;
        this.position = position;
        this.team = team;
    }

    @Override
    public String getId() {
        return name.toLowerCase().replace(" ", "_");
    }

    @Override
    public String getName() {
        return name;
    }

    public String getPosition() {
        return position;
    }

    public String getTeam() {
        return team;
    }
}
