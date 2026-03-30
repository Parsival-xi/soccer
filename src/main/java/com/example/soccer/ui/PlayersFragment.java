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
import com.example.soccer.model.Player;
import com.example.soccer.repository.PlayerRepository;

import android.widget.EditText;

import java.util.ArrayList;
import java.util.List;

public class PlayersFragment extends Fragment {

    private PlayerRepository playerRepository;
    private SimpleAdapter adapter;

    public PlayersFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_players, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerPlayers);
        EditText search = view.findViewById(R.id.searchPlayers);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new SimpleAdapter();
        recyclerView.setAdapter(adapter);

        playerRepository = new PlayerRepository();
        DataProvider provider = new DataProvider();

        for (Player p : provider.createSamplePlayers()) {
            playerRepository.add(p);
        }

        showPlayers(playerRepository.getAll());

        search.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String keyword = s.toString().trim();

                List<Player> filtered = playerRepository.filter(player ->
                        player.getName().toLowerCase().contains(keyword.toLowerCase())
                                || player.getTeam().toLowerCase().contains(keyword.toLowerCase())
                );

                showPlayers(filtered);
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        return view;
    }

    private void showPlayers(List<Player> players) {
        List<String> displayList = new ArrayList<>();

        for (Player p : players) {
            displayList.add(p.getName() + " - " + p.getPosition() + " (" + p.getTeam() + ")");
        }

        adapter.setItems(displayList);
    }
}