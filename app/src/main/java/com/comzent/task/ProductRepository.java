package com.comzent.task;

import android.app.Application;
import androidx.lifecycle.LiveData;
import java.util.List;

public class ProductRepository {
    private final CategoryDao categoryDao;
    private final ProductDao productDao;
    private final LiveData<List<CategoryWithProducts>> allCategoriesWithProducts;

    public ProductRepository(Application application) {

        AppDatabase db = AppDatabase.getDatabase(application);
        categoryDao = db.categoryDao();
        productDao = db.productDao();

        allCategoriesWithProducts = categoryDao.getAllCategoriesWithProducts();
    }
    public LiveData<List<CategoryWithProducts>> getAllCategoriesWithProducts() {
        return allCategoriesWithProducts;
    }

    /**
     * Inserts a new product. If the category for the product doesn't exist, it creates a new category first.
     * This operation runs on a background thread using the database executor.
     * @param categoryName The name of the category.
     * @param productName The name of the product.
     * @param price The price of the product.
     * @param description The description of the product.
     */
    public void insertCategoryAndProduct(String categoryName, String productName, double price, String description) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            Category existingCategory = categoryDao.getCategoryByName(categoryName);
            int categoryId;

            if (existingCategory != null) {

                categoryId = existingCategory.getId();
            } else {
                Category newCategory = new Category(categoryName);
                categoryId = (int) categoryDao.insert(newCategory);
            }
            Product newProduct = new Product(categoryId, productName, price, description);
            productDao.insert(newProduct);
        });
    }
}