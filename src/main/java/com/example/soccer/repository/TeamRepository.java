package com.example.soccer.repository;

import com.example.soccer.model.Team;
import java.util.List;

public class TeamRepository extends Repository<Team> {

    public List<Team> filterByLeague(String league) {
        return filter(t -> t.getLeague().equalsIgnoreCase(league));
    }
}
