package com.example.soccerapp.ui;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.soccerapp.R;
import com.example.soccerapp.adapter.MatchAdapter;
import com.example.soccerapp.data.DataProvider;
import com.example.soccerapp.model.Match;
import com.example.soccerapp.repository.MatchRepository;
import java.util.List;

public class MatchesFragment extends Fragment {
    private MatchAdapter adapter;
    private MatchRepository repository;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_matches, container, false);

        DataProvider dataProvider = new DataProvider();
        repository = new MatchRepository();
        for (Match match : dataProvider.createSampleMatches()) {
            repository.add(match);
        }

        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new MatchAdapter(repository.getAll());
        recyclerView.setAdapter(adapter);

        EditText searchBar = view.findViewById(R.id.searchBar);
        searchBar.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                String query = s.toString().toLowerCase();
                List<Match> filtered = repository.filter(
                        match -> match.getHomeTeam().toLowerCase().contains(query)
                                || match.getAwayTeam().toLowerCase().contains(query)
                );
                adapter.updateList(filtered);
            }
            @Override public void afterTextChanged(Editable s) {}
        });

        return view;
    }
}