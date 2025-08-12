package com.comzent.task;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int VIEW_TYPE_CATEGORY = 0;
    private static final int VIEW_TYPE_PRODUCT = 1;

    private List<Object> itemList;

    public MainAdapter() {
        this.itemList = new ArrayList<>();
    }

    /**
     * Updates the adapter's data with new categories and their products.
     * This flattens the CategoryWithProducts structure into a single list
     * where categories appear as headers followed by their products.
     * @param categoriesWithProducts A list of CategoryWithProducts objects.
     */
    public void setData(List<CategoryWithProducts> categoriesWithProducts) {
        itemList.clear();
        for (CategoryWithProducts cwp : categoriesWithProducts) {
            itemList.add(cwp.category);
            itemList.addAll(cwp.products);
        }
        notifyDataSetChanged();
    }

    /**
     * Determines the view type for a given position based on the object's type.
     */
    @Override
    public int getItemViewType(int position) {
        if (itemList.get(position) instanceof Category) {
            return VIEW_TYPE_CATEGORY;
        } else {
            return VIEW_TYPE_PRODUCT;
        }
    }

    /**
     * Creates new ViewHolder instances based on the view type.
     */
    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == VIEW_TYPE_CATEGORY) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_category, parent, false);
            return new CategoryViewHolder(view);
        } else {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_product, parent, false);
            return new ProductViewHolder(view);
        }
    }

    @SuppressLint("DefaultLocale")
    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if (getItemViewType(position) == VIEW_TYPE_CATEGORY) {
            Category category = (Category) itemList.get(position);
            ((CategoryViewHolder) holder).tvCategoryName.setText(category.getName());
        } else {
            Product product = (Product) itemList.get(position);
            ProductViewHolder productHolder = (ProductViewHolder) holder;
            productHolder.tvProductName.setText(product.getName());
            productHolder.tvProductPrice.setText(String.format("$%.2f", product.getPrice()));
            productHolder.tvProductDescription.setText(product.getDescription());
        }
    }

    /**
     * Returns the total number of items in the combined list.
     */
    @Override
    public int getItemCount() {
        return itemList.size();
    }
    public static class CategoryViewHolder extends RecyclerView.ViewHolder {
        TextView tvCategoryName;

        public CategoryViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCategoryName = itemView.findViewById(R.id.tvCategoryName);
        }
    }
    public static class ProductViewHolder extends RecyclerView.ViewHolder {
        TextView tvProductName, tvProductPrice, tvProductDescription;

        public ProductViewHolder(@NonNull View itemView) {
            super(itemView);
            tvProductName = itemView.findViewById(R.id.tvProductName);
            tvProductPrice = itemView.findViewById(R.id.tvProductPrice);
            tvProductDescription = itemView.findViewById(R.id.tvProductDescription);
        }
    }
}