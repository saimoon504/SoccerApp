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
import com.example.soccerapp.adapter.PlayerAdapter;
import com.example.soccerapp.data.DataProvider;
import com.example.soccerapp.model.Player;
import com.example.soccerapp.repository.PlayerRepository;
import java.util.List;

public class PlayersFragment extends Fragment {
    private PlayerAdapter adapter;
    private PlayerRepository repository;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_players, container, false);

        DataProvider dataProvider = new DataProvider();
        repository = new PlayerRepository();
        for (Player player : dataProvider.createSamplePlayers()) {
            repository.add(player);
        }

        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new PlayerAdapter(repository.getAll());
        recyclerView.setAdapter(adapter);

        EditText searchBar = view.findViewById(R.id.searchBar);
        searchBar.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                String query = s.toString().toLowerCase();
                List<Player> filtered = repository.filter(
                        player -> player.getName().toLowerCase().contains(query)
                                || player.getPosition().toLowerCase().contains(query)
                                || player.getTeam().toLowerCase().contains(query)
                );
                adapter.updateList(filtered);
            }
            @Override public void afterTextChanged(Editable s) {}
        });

        return view;
    }
}