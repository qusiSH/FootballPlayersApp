
package com.example.task1;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.task1.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private ViewModel viewModel;
    private PlayerAdapter playerAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        viewModel = new ViewModelProvider(this)
                .get(ViewModel.class);
        playerAdapter = new PlayerAdapter();

        binding.playersRecyclerView.setLayoutManager(
                new LinearLayoutManager(this)
        );

        binding.playersRecyclerView.setAdapter(playerAdapter);

        viewModel.getAllPlayers().observe(this, players -> {
            playerAdapter.setPlayers(players);
        });

        viewModel.getAllTeams().observe(this, teams -> {
            playerAdapter.setTeams(teams);
        });

        binding.fabAddPlayer.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    add_player.class
            );

            startActivity(intent);
        });
    }
}
