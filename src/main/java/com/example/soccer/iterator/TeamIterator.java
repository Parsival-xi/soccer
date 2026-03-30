package com.example.soccer.iterator;


import com.example.soccer.model.Team;
import java.util.List;

public class TeamIterator implements CustomIterator<Team> {

    private List<Team> teams;
    private int index;

    public TeamIterator(List<Team> teams) {
        this.teams = teams;
        this.index = 0;
    }

    @Override
    public boolean hasNext() {
        return index < teams.size();
    }

    @Override
    public Team next() {
        return teams.get(index++);
    }
}
