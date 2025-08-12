package com.comzent.task;

import androidx.room.Dao;
import androidx.room.Insert;

@Dao
public interface ProductDao {
    @Insert
    void insert(Product product);
}