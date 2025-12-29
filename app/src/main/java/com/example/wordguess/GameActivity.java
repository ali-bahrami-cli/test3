package com.example.wordguess;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import java.util.Locale;

public class GameActivity extends AppCompatActivity {
    private GameViewModel viewModel;
    private TextView wordDisplayTextView;
    private TextView hintTextView;
    private TextView scoreTextView;
    private TextView mistakesTextView;
    private TextView categoryTextView;
    private Button[] letterButtons;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);
        
        viewModel = new ViewModelProvider(this).get(GameViewModel.class);
        
        // Initialize views
        wordDisplayTextView = findViewById(R.id.wordDisplayTextView);
        hintTextView = findViewById(R.id.hintTextView);
        scoreTextView = findViewById(R.id.scoreTextView);
        mistakesTextView = findViewById(R.id.mistakesTextView);
        categoryTextView = findViewById(R.id.categoryTextView);
        
        // Initialize letter buttons
        initLetterButtons();
        
        // Start game with medium difficulty
        viewModel.startNewGame(2);
        
        // Observe LiveData
        viewModel.getCurrentWord().observe(this, word -> {
            updateWordDisplay();
            hintTextView.setText("راهنما: " + word.getHint());
            categoryTextView.setText("دسته‌بندی: " + word.getCategory());
        });
        
        viewModel.getScore().observe(this, score -> {
            scoreTextView.setText("امتیاز: " + score);
        });
        
        viewModel.getMistakes().observe(this, mistakes -> {
            mistakesTextView.setText("خطاها: " + mistakes + "/6");
            updateHangmanDrawing(mistakes);
        });
        
        viewModel.getGuessedLetters().observe(this, letters -> {
            updateWordDisplay();
        });
        
        // Back button
        Button backButton = findViewById(R.id.backButton);
        backButton.setOnClickListener(v -> finish());
    }
    
    private void initLetterButtons() {
        // Persian letters
        String[] persianLetters = {
            "ا", "ب", "پ", "ت", "ث", "ج", "چ", "ح", "خ", 
            "د", "ذ", "ر", "ز", "ژ", "س", "ش", "ص", "ض", 
            "ط", "ظ", "ع", "غ", "ف", "ق", "ک", "گ", "ل", 
            "م", "ن", "و", "ه", "ی"
        };
        
        letterButtons = new Button[persianLetters.length];
        
        for (int i = 0; i < persianLetters.length; i++) {
            String buttonId = "letterButton" + i;
            int resId = getResources().getIdentifier(buttonId, "id", getPackageName());
            letterButtons[i] = findViewById(resId);
            
            final int index = i;
            final String letter = persianLetters[i];
            
            letterButtons[i].setOnClickListener(v -> {
                onLetterClick(letter, index);
            });
        }
    }
    
    private void onLetterClick(String letter, int buttonIndex) {
        if (viewModel.isGameOver() || viewModel.isWordGuessed()) {
            return;
        }
        
        boolean isCorrect = viewModel.checkLetter(letter.charAt(0));
        
        // Disable the clicked button
        letterButtons[buttonIndex].setEnabled(false);
        
        if (isCorrect) {
            letterButtons[buttonIndex].setBackgroundColor(
                getResources().getColor(android.R.color.holo_green_light)
            );
            viewModel.updateScore(10);
        } else {
            letterButtons[buttonIndex].setBackgroundColor(
                getResources().getColor(android.R.color.holo_red_light)
            );
        }
        
        // Check game state
        if (viewModel.isWordGuessed()) {
            viewModel.updateScore(50); // Bonus for completing word
            Toast.makeText(this, "آفرین! کلمه را حدس زدید!", Toast.LENGTH_SHORT).show();
            viewModel.saveGameResult();
            
            // Start new word after delay
            new android.os.Handler().postDelayed(() -> {
                viewModel.startNewGame(2);
                resetLetterButtons();
            }, 2000);
        } else if (viewModel.isGameOver()) {
            WordEntity word = viewModel.getCurrentWord().getValue();
            Toast.makeText(this, "بازی تمام شد! کلمه: " + word.getWord(), 
                Toast.LENGTH_SHORT).show();
            viewModel.saveGameResult();
            
            // Return to main activity after delay
            new android.os.Handler().postDelayed(() -> {
                finish();
            }, 3000);
        }
    }
    
    private void updateWordDisplay() {
        String display = viewModel.getDisplayWord();
        wordDisplayTextView.setText(display);
    }
    
    private void updateHangmanDrawing(int mistakes) {
        // You can add hangman drawing logic here if needed
        // For now, we'll just show the mistake count
    }
    
    private void resetLetterButtons() {
        for (Button button : letterButtons) {
            button.setEnabled(true);
            button.setBackgroundColor(
                getResources().getColor(android.R.color.darker_gray)
            );
        }
    }
}