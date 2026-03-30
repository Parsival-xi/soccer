package com.example.soccer.data;

import com.example.soccer.model.Match;
import com.example.soccer.model.Player;
import com.example.soccer.model.Team;

import java.util.ArrayList;
import java.util.List;

public class DataProvider {

    public List<Team> createSampleTeams() {
        List<Team> teams = new ArrayList<>();
        teams.add(new Team("FC Barcelona", "Spain", "La Liga"));
        teams.add(new Team("Manchester United", "England", "Premier League"));
        teams.add(new Team("Bayern Munich", "Germany", "Bundesliga"));
        teams.add(new Team("Juventus", "Italy", "Serie A"));
        teams.add(new Team("Paris Saint-Germain", "France", "Ligue 1"));
        return teams;
    }

    public List<Player> createSamplePlayers() {
        List<Player> players = new ArrayList<>();
        players.add(new Player("Lionel Messi", "Forward", "FC Barcelona"));
        players.add(new Player("Cristiano Ronaldo", "Forward", "Juventus"));
        players.add(new Player("Robert Lewandowski", "Forward", "Bayern Munich"));
        players.add(new Player("Bruno Fernandes", "Midfielder", "Manchester United"));
        players.add(new Player("Kylian Mbappé", "Forward", "Paris Saint-Germain"));
        return players;
    }

    public List<Match> createSampleMatches() {
        List<Match> matches = new ArrayList<>();
        matches.add(new Match("FC Barcelona", "Real Madrid", "2-1"));
        matches.add(new Match("Manchester United", "Liverpool", "0-3"));
        matches.add(new Match("Bayern Munich", "Borussia Dortmund", "4-2"));
        matches.add(new Match("Juventus", "AC Milan", "1-1"));
        matches.add(new Match("Paris Saint-Germain", "Lyon", "3-0"));
        return matches;
    }
}
