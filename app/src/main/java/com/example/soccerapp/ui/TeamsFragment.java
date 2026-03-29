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
import com.example.soccerapp.adapter.TeamAdapter;
import com.example.soccerapp.data.DataProvider;
import com.example.soccerapp.model.Team;
import com.example.soccerapp.repository.TeamRepository;
import java.util.List;

public class TeamsFragment extends Fragment {
    private TeamAdapter adapter;
    private TeamRepository repository;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_teams, container, false);

        DataProvider dataProvider = new DataProvider();
        repository = new TeamRepository();
        for (Team team : dataProvider.createSampleTeams()) {
            repository.add(team);
        }

        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new TeamAdapter(repository.getAll());
        recyclerView.setAdapter(adapter);

        EditText searchBar = view.findViewById(R.id.searchBar);
        searchBar.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                String query = s.toString().toLowerCase();
                List<Team> filtered = repository.filter(
                        team -> team.getName().toLowerCase().contains(query)
                                || team.getLeague().toLowerCase().contains(query)
                );
                adapter.updateList(filtered);
            }
            @Override public void afterTextChanged(Editable s) {}
        });

        return view;
    }
}