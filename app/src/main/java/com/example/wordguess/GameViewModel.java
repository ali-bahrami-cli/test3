package com.example.wordguess;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import java.util.List;

public class GameViewModel extends AndroidViewModel {
    private WordRepository repository;
    private MutableLiveData<WordEntity> currentWord;
    private MutableLiveData<PlayerEntity> currentPlayer;
    private MutableLiveData<Integer> score;
    private MutableLiveData<Integer> mistakes;
    private MutableLiveData<String> guessedLetters;
    private MutableLiveData<List<PlayerEntity>> leaderboard;
    
    public GameViewModel(@NonNull Application application) {
        super(application);
        repository = new WordRepository(application);
        currentWord = new MutableLiveData<>();
        currentPlayer = new MutableLiveData<>();
        score = new MutableLiveData<>();
        mistakes = new MutableLiveData<>();
        guessedLetters = new MutableLiveData<>();
        leaderboard = new MutableLiveData<>();
        
        score.setValue(0);
        mistakes.setValue(0);
        guessedLetters.setValue("");
    }
    
    // Getters
    public MutableLiveData<WordEntity> getCurrentWord() { return currentWord; }
    public MutableLiveData<PlayerEntity> getCurrentPlayer() { return currentPlayer; }
    public MutableLiveData<Integer> getScore() { return score; }
    public MutableLiveData<Integer> getMistakes() { return mistakes; }
    public MutableLiveData<String> getGuessedLetters() { return guessedLetters; }
    public MutableLiveData<List<PlayerEntity>> getLeaderboard() { return leaderboard; }
    
    // Game Methods
    public void startNewGame(int difficulty) {
        WordEntity word = repository.getRandomWordByDifficulty(difficulty);
        currentWord.setValue(word);
        mistakes.setValue(0);
        guessedLetters.setValue("");
    }
    
    public void startNewGameByCategory(String category) {
        WordEntity word = repository.getRandomWordByCategory(category);
        currentWord.setValue(word);
        mistakes.setValue(0);
        guessedLetters.setValue("");
    }
    
    public boolean checkLetter(char letter) {
        String word = currentWord.getValue().getWord().toLowerCase();
        String letterStr = String.valueOf(letter).toLowerCase();
        String currentGuessed = guessedLetters.getValue();
        
        if (currentGuessed.contains(letterStr)) {
            return false; // Letter already guessed
        }
        
        guessedLetters.setValue(currentGuessed + letterStr);
        
        if (word.contains(letterStr)) {
            return true; // Correct letter
        } else {
            mistakes.setValue(mistakes.getValue() + 1);
            return false; // Wrong letter
        }
    }
    
    public boolean isWordGuessed() {
        String word = currentWord.getValue().getWord().toLowerCase();
        String guessed = guessedLetters.getValue();
        
        for (char c : word.toCharArray()) {
            if (!guessed.contains(String.valueOf(c))) {
                return false;
            }
        }
        return true;
    }
    
    public boolean isGameOver() {
        return mistakes.getValue() >= 6; // 6 wrong guesses allowed
    }
    
    public void updateScore(int points) {
        score.setValue(score.getValue() + points);
    }
    
    public void resetScore() {
        score.setValue(0);
    }
    
    public String getDisplayWord() {
        String word = currentWord.getValue().getWord().toLowerCase();
        String guessed = guessedLetters.getValue();
        StringBuilder display = new StringBuilder();
        
        for (char c : word.toCharArray()) {
            if (guessed.contains(String.valueOf(c))) {
                display.append(c).append(" ");
            } else {
                display.append("_ ");
            }
        }
        
        return display.toString().trim();
    }
    
    // Player Methods
    public void createPlayer(String name) {
        String currentDate = new java.text.SimpleDateFormat("yyyy-MM-dd", 
            java.util.Locale.getDefault()).format(new java.util.Date());
        
        PlayerEntity player = new PlayerEntity(name, 0, 0, 0, currentDate);
        repository.insertPlayer(player);
        
        // Retrieve the created player
        PlayerEntity createdPlayer = repository.getPlayerByName(name);
        currentPlayer.setValue(createdPlayer);
    }
    
    public void loadPlayer(String name) {
        PlayerEntity player = repository.getPlayerByName(name);
        if (player != null) {
            currentPlayer.setValue(player);
        }
    }
    
    public void saveGameResult() {
        PlayerEntity player = currentPlayer.getValue();
        if (player != null) {
            repository.updatePlayerScore(
                player.getId(), 
                score.getValue(), 
                isWordGuessed() ? 1 : 0
            );
        }
    }
    
    public void loadLeaderboard() {
        leaderboard.setValue(repository.getTopPlayers());
    }
}