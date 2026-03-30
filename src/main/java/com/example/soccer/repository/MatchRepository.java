package com.example.soccer.repository;

import com.example.soccer.model.Match;
import java.util.List;

public class MatchRepository extends Repository<Match> {

    public List<Match> filterByTeam(String team) {
        return filter(m ->
                m.getHomeTeam().equalsIgnoreCase(team) ||
                        m.getAwayTeam().equalsIgnoreCase(team)
        );
    }
}
