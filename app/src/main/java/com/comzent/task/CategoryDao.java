package com.comzent.task;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import java.util.List;

@Dao
public interface CategoryDao {
    @Insert
    long insert(Category category);
    @Query("SELECT * FROM categories WHERE name = :categoryName LIMIT 1")
    Category getCategoryByName(String categoryName);
    @Transaction
    @Query("SELECT * FROM categories ORDER BY name ASC")
    LiveData<List<CategoryWithProducts>> getAllCategoriesWithProducts();
}