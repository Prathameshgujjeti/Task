package com.comzent.task;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import java.util.List;

public class ProductViewModel extends AndroidViewModel {
    private final ProductRepository repository;
    private final LiveData<List<CategoryWithProducts>> allCategoriesWithProducts;

    public ProductViewModel(Application application) {
        super(application);
        repository = new ProductRepository(application);
        allCategoriesWithProducts = repository.getAllCategoriesWithProducts();
    }
    public LiveData<List<CategoryWithProducts>> getAllCategoriesWithProducts() {
        return allCategoriesWithProducts;
    }

    public void insertCategoryAndProduct(String categoryName, String productName, double price, String description) {
        repository.insertCategoryAndProduct(categoryName, productName, price, description);
    }
}