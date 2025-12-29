package com.example.wordguess;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "words")
public class WordEntity {
    @PrimaryKey(autoGenerate = true)
    private int id;
    
    private String word;
    private String hint;
    private String category;
    private int difficulty;
    
    public WordEntity(String word, String hint, String category, int difficulty) {
        this.word = word;
        this.hint = hint;
        this.category = category;
        this.difficulty = difficulty;
    }
    
    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getWord() { return word; }
    public String getHint() { return hint; }
    public String getCategory() { return category; }
    public int getDifficulty() { return difficulty; }
}