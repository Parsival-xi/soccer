package com.example.soccer.model;

public class Team implements SoccerEntity {
    private String name;
    private String country;
    private String league;

    public Team(String name, String country, String league) {
        if (name == null || name.isEmpty()) throw new IllegalArgumentException("Invalid team name");
        if (country == null || country.isEmpty()) throw new IllegalArgumentException("Invalid country");
        if (league == null || league.isEmpty()) throw new IllegalArgumentException("Invalid league");

        this.name = name;
        this.country = country;
        this.league = league;
    }

    @Override
    public String getId() {
        return name.toLowerCase().replace(" ", "_");
    }

    @Override
    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public String getLeague() {
        return league;
    }
}
