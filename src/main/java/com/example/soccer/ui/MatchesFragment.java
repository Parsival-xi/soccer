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
import com.example.soccer.model.Match;
import com.example.soccer.repository.MatchRepository;

import android.widget.EditText;

import java.util.ArrayList;
import java.util.List;

public class MatchesFragment extends Fragment {

    private MatchRepository matchRepository;
    private SimpleAdapter adapter;

    public MatchesFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_matches, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerMatches);
        EditText search = view.findViewById(R.id.searchMatches);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new SimpleAdapter();
        recyclerView.setAdapter(adapter);

        matchRepository = new MatchRepository();
        DataProvider provider = new DataProvider();

        for (Match m : provider.createSampleMatches()) {
            matchRepository.add(m);
        }

        showMatches(matchRepository.getAll());

        search.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String keyword = s.toString().trim();

                List<Match> filtered = matchRepository.filter(match ->
                        match.getHomeTeam().toLowerCase().contains(keyword.toLowerCase())
                                || match.getAwayTeam().toLowerCase().contains(keyword.toLowerCase())
                );

                showMatches(filtered);
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        return view;
    }

    private void showMatches(List<Match> matches) {
        List<String> displayList = new ArrayList<>();

        for (Match m : matches) {
            displayList.add(m.getHomeTeam() + " vs " + m.getAwayTeam() + " | Score: " + m.getScore());
        }

        adapter.setItems(displayList);
    }
}