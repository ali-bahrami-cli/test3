package com.example.wordguess;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "players")
public class PlayerEntity {
    @PrimaryKey(autoGenerate = true)
    private int id;
    
    private String name;
    private int score;
    private int gamesPlayed;
    private int wordsGuessed;
    private String date;
    
    public PlayerEntity(String name, int score, int gamesPlayed, int wordsGuessed, String date) {
        this.name = name;
        this.score = score;
        this.gamesPlayed = gamesPlayed;
        this.wordsGuessed = wordsGuessed;
        this.date = date;
    }
    
    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }
    public int getGamesPlayed() { return gamesPlayed; }
    public void setGamesPlayed(int gamesPlayed) { this.gamesPlayed = gamesPlayed; }
    public int getWordsGuessed() { return wordsGuessed; }
    public void setWordsGuessed(int wordsGuessed) { this.wordsGuessed = wordsGuessed; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
}