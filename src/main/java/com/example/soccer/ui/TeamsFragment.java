package com.example.soccer.ui;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.soccer.R;
import com.example.soccer.data.DataProvider;
import com.example.soccer.iterator.TeamIterator;
import com.example.soccer.model.Team;
import com.example.soccer.repository.TeamRepository;
import com.google.android.material.textfield.TextInputEditText;

import android.widget.EditText;

import java.util.ArrayList;
import java.util.List;

public class TeamsFragment extends Fragment {

    private TeamRepository teamRepository;
    private SimpleAdapter adapter;

    public TeamsFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_teams, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerTeams);
        EditText search = view.findViewById(R.id.searchTeams);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new SimpleAdapter();
        recyclerView.setAdapter(adapter);

        teamRepository = new TeamRepository();
        DataProvider provider = new DataProvider();

        for (Team t : provider.createSampleTeams()) {
            teamRepository.add(t);
        }

        showTeams(teamRepository.getAll());

        search.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String keyword = s.toString().trim();

                List<Team> filtered = teamRepository.filter(team ->
                        team.getName().toLowerCase().contains(keyword.toLowerCase())
                );

                showTeams(filtered);
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        return view;
    }

    private void showTeams(List<Team> teams) {
        List<String> displayList = new ArrayList<>();

        TeamIterator iterator = new TeamIterator(teams);
        while (iterator.hasNext()) {
            Team team = iterator.next();
            displayList.add(team.getName() + " (" + team.getLeague() + ")");
        }

        adapter.setItems(displayList);
    }
}