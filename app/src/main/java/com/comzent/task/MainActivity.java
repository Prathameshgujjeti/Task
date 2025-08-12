package com.comzent.task;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.textfield.TextInputEditText;
import android.widget.Toast; // Added for user feedback

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private FloatingActionButton fabAdd;
    private ProductViewModel productViewModel;
    private MainAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        fabAdd = findViewById(R.id.fabAdd);

        productViewModel = new ViewModelProvider(this).get(ProductViewModel.class);

        adapter = new MainAdapter();
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        productViewModel.getAllCategoriesWithProducts().observe(this, categoriesWithProducts -> {
            adapter.setData(categoriesWithProducts);
        });

        fabAdd.setOnClickListener(v -> showAddDialog());
    }

    /**
     * Displays a dialog to add a new product along with its category.
     * If the category already exists, the product is added to it.
     */
    private void showAddDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_add_all, null);

        final TextInputEditText etCategoryName = dialogView.findViewById(R.id.etCategoryName);
        final TextInputEditText etProductName = dialogView.findViewById(R.id.etProductName);
        final TextInputEditText etProductPrice = dialogView.findViewById(R.id.etProductPrice);
        final TextInputEditText etProductDescription = dialogView.findViewById(R.id.etProductDescription);

        builder.setView(dialogView)
                .setTitle("Add New Product")
                .setPositiveButton("Add", (dialog, id) -> {
                    String categoryName = etCategoryName.getText().toString().trim();
                    String productName = etProductName.getText().toString().trim();
                    String priceStr = etProductPrice.getText().toString().trim();
                    String description = etProductDescription.getText().toString().trim();


                    if (categoryName.isEmpty() || productName.isEmpty() || priceStr.isEmpty()) {
                        Toast.makeText(MainActivity.this, "Category, Product Name, and Price are required!", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    try {
                        double price = Double.parseDouble(priceStr);

                        productViewModel.insertCategoryAndProduct(categoryName, productName, price, description);
                        Toast.makeText(MainActivity.this, "Product added!", Toast.LENGTH_SHORT).show();
                    } catch (NumberFormatException e) {
                        Toast.makeText(MainActivity.this, "Invalid price format. Please enter a number.", Toast.LENGTH_LONG).show();
                    }
                })
                .setNegativeButton("Cancel", (dialog, id) -> dialog.cancel());

        AlertDialog dialog = builder.create();
        dialog.show();
    }
}