package com.example.wordguess;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import java.util.List;

public class LeaderboardActivity extends AppCompatActivity {
    private GameViewModel viewModel;
    private ListView leaderboardListView;
    private Button backButton;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);
        
        viewModel = new ViewModelProvider(this).get(GameViewModel.class);
        
        leaderboardListView = findViewById(R.id.leaderboardListView);
        backButton = findViewById(R.id.backButton);
        
        // Load leaderboard
        viewModel.loadLeaderboard();
        
        // Observe leaderboard data
        viewModel.getLeaderboard().observe(this, players -> {
            displayLeaderboard(players);
        });
        
        backButton.setOnClickListener(v -> finish());
    }
    
    private void displayLeaderboard(List<PlayerEntity> players) {
        if (players == null || players.isEmpty()) {
            return;
        }
        
        String[] leaderboardData = new String[players.size()];
        
        for (int i = 0; i < players.size(); i++) {
            PlayerEntity player = players.get(i);
            leaderboardData[i] = String.format(
                Locale.getDefault(),
                "%d. %s - امتیاز: %d | بازی: %d | کلمات: %d",
                i + 1,
                player.getName(),
                player.getScore(),
                player.getGamesPlayed(),
                player.getWordsGuessed()
            );
        }
        
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
            this,
            android.R.layout.simple_list_item_1,
            leaderboardData
        );
        
        leaderboardListView.setAdapter(adapter);
    }
}