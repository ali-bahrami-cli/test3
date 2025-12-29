package com.example.wordguess;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

public class MainActivity extends AppCompatActivity {
    private GameViewModel viewModel;
    private EditText playerNameEditText;
    private Button startGameButton;
    private Button viewLeaderboardButton;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        viewModel = new ViewModelProvider(this).get(GameViewModel.class);
        
        playerNameEditText = findViewById(R.id.playerNameEditText);
        startGameButton = findViewById(R.id.startGameButton);
        viewLeaderboardButton = findViewById(R.id.viewLeaderboardButton);
        
        startGameButton.setOnClickListener(v -> {
            String playerName = playerNameEditText.getText().toString().trim();
            
            if (TextUtils.isEmpty(playerName)) {
                Toast.makeText(MainActivity.this, 
                    "لطفاً نام خود را وارد کنید", Toast.LENGTH_SHORT).show();
                return;
            }
            
            viewModel.createPlayer(playerName);
            Intent intent = new Intent(MainActivity.this, GameActivity.class);
            startActivity(intent);
        });
        
        viewLeaderboardButton.setOnClickListener(v -> {
            viewModel.loadLeaderboard();
            Intent intent = new Intent(MainActivity.this, LeaderboardActivity.class);
            startActivity(intent);
        });
        
        // Initialize database with sample words
        initializeDatabase();
    }
    
    private void initializeDatabase() {
        WordRepository repository = new WordRepository(this);
        
        // Check if database is empty
        if (repository.getAllWords().isEmpty()) {
            // Add sample words
            repository.insertWords(getSampleWords());
        }
    }
    
    private java.util.List<WordEntity> getSampleWords() {
        java.util.List<WordEntity> words = new java.util.ArrayList<>();
        
        // Persian words
        words.add(new WordEntity("گربه", "حیوان خانگی", "حیوانات", 1));
        words.add(new WordEntity("سگ", "بامزه و وفادار", "حیوانات", 1));
        words.add(new WordEntity("پروانه", "ماهی رنگارنگ", "حیوانات", 2));
        words.add(new WordEntity("فیل", "حیوان بزرگ", "حیوانات", 2));
        words.add(new WordEntity("کتاب", "برای مطالعه", "اشیاء", 1));
        words.add(new WordEntity("ماشین", "حمل و نقل", "وسایل نقلیه", 1));
        words.add(new WordEntity("هواپیما", "در آسمان", "وسایل نقلیه", 2));
        words.add(new WordEntity("کوه", "ارتفاع زیاد", "طبیعت", 2));
        words.add(new WordEntity("دریا", "آب شور", "طبیعت", 1));
        words.add(new WordEntity("خورشید", "گرمایی", "طبیعت", 1));
        words.add(new WordEntity("گل", "زیبا و خوشبو", "طبیعت", 1));
        words.add(new WordEntity("درخت", "سایه‌دار", "طبیعت", 1));
        words.add(new WordEntity("ریاضیات", "اعداد", "درسی", 3));
        words.add(new WordEntity("فیزیک", "قوانین طبیعت", "درسی", 3));
        words.add(new WordEntity("تاریخ", "گذشته", "درسی", 2));
        words.add(new WordEntity("کشور", "سرزمین", "جغرافیا", 2));
        
        return words;
    }
}