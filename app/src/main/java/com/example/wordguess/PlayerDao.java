package com.example.wordguess;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

@Dao
public interface PlayerDao {
    @Insert
    void insert(PlayerEntity player);
    
    @Update
    void update(PlayerEntity player);
    
    @Delete
    void delete(PlayerEntity player);
    
    @Query("SELECT * FROM players")
    List<PlayerEntity> getAllPlayers();
    
    @Query("SELECT * FROM players WHERE id = :playerId")
    PlayerEntity getPlayerById(int playerId);
    
    @Query("SELECT * FROM players WHERE name = :name")
    PlayerEntity getPlayerByName(String name);
    
    @Query("SELECT * FROM players ORDER BY score DESC")
    List<PlayerEntity> getPlayersByScore();
    
    @Query("SELECT * FROM players ORDER BY score DESC LIMIT 10")
    List<PlayerEntity> getTopPlayers();
    
    @Query("UPDATE players SET score = score + :points, gamesPlayed = gamesPlayed + 1, wordsGuessed = wordsGuessed + :wordsCount WHERE id = :playerId")
    void updatePlayerScore(int playerId, int points, int wordsCount);
    
    @Query("DELETE FROM players")
    void deleteAllPlayers();
}