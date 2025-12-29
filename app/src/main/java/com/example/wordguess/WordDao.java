package com.example.wordguess;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

@Dao
public interface WordDao {
    @Insert
    void insert(WordEntity word);
    
    @Insert
    void insertAll(List<WordEntity> words);
    
    @Update
    void update(WordEntity word);
    
    @Delete
    void delete(WordEntity word);
    
    @Query("SELECT * FROM words")
    List<WordEntity> getAllWords();
    
    @Query("SELECT * FROM words WHERE id = :wordId")
    WordEntity getWordById(int wordId);
    
    @Query("SELECT * FROM words WHERE category = :category")
    List<WordEntity> getWordsByCategory(String category);
    
    @Query("SELECT * FROM words WHERE difficulty = :difficulty")
    List<WordEntity> getWordsByDifficulty(int difficulty);
    
    @Query("SELECT * FROM words WHERE category = :category AND difficulty = :difficulty")
    List<WordEntity> getWordsByCategoryAndDifficulty(String category, int difficulty);
    
    @Query("SELECT * FROM words ORDER BY RANDOM() LIMIT 1")
    WordEntity getRandomWord();
    
    @Query("SELECT * FROM words WHERE difficulty = :difficulty ORDER BY RANDOM() LIMIT 1")
    WordEntity getRandomWordByDifficulty(int difficulty);
    
    @Query("SELECT * FROM words WHERE category = :category ORDER BY RANDOM() LIMIT 1")
    WordEntity getRandomWordByCategory(String category);
    
    @Query("DELETE FROM words")
    void deleteAllWords();
}