package com.example.soccerapp.iterator;

import com.example.soccerapp.model.Team;
import java.util.List;

public class TeamIterator implements CustomIterator<Team> {
    private List<Team> teams;
    private int index = 0;

    public TeamIterator(List<Team> teams) {
        this.teams = teams;
    }

    @Override
    public boolean hasNext() {
        return index < teams.size();
    }

    @Override
    public Team next() {
        if (!hasNext()) throw new java.util.NoSuchElementException("No more teams");
        return teams.get(index++);
    }
}