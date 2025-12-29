package com.example.wordguess;

import android.content.Context;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class WordRepository {
    private WordDao wordDao;
    private PlayerDao playerDao;
    private ExecutorService executorService;
    
    public WordRepository(Context context) {
        AppDatabase database = AppDatabase.getInstance(context);
        wordDao = database.wordDao();
        playerDao = database.playerDao();
        executorService = Executors.newFixedThreadPool(4);
    }
    
    // Word Operations
    public void insertWord(WordEntity word) {
        executorService.execute(() -> wordDao.insert(word));
    }
    
    public void insertWords(List<WordEntity> words) {
        executorService.execute(() -> wordDao.insertAll(words));
    }
    
    public WordEntity getRandomWord() {
        return wordDao.getRandomWord();
    }
    
    public WordEntity getRandomWordByDifficulty(int difficulty) {
        return wordDao.getRandomWordByDifficulty(difficulty);
    }
    
    public WordEntity getRandomWordByCategory(String category) {
        return wordDao.getRandomWordByCategory(category);
    }
    
    public List<WordEntity> getAllWords() {
        return wordDao.getAllWords();
    }
    
    // Player Operations
    public void insertPlayer(PlayerEntity player) {
        executorService.execute(() -> playerDao.insert(player));
    }
    
    public void updatePlayerScore(int playerId, int points, int wordsCount) {
        executorService.execute(() -> playerDao.updatePlayerScore(playerId, points, wordsCount));
    }
    
    public PlayerEntity getPlayerById(int playerId) {
        return playerDao.getPlayerById(playerId);
    }
    
    public PlayerEntity getPlayerByName(String name) {
        return playerDao.getPlayerByName(name);
    }
    
    public List<PlayerEntity> getTopPlayers() {
        return playerDao.getTopPlayers();
    }
    
    public List<PlayerEntity> getAllPlayers() {
        return playerDao.getAllPlayers();
    }
}