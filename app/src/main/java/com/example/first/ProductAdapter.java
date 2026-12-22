
package com.example.first;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {

    Context context;
    ArrayList<ProductList> arrayList;

    public ProductAdapter(Context context, ArrayList<ProductList> arrayList) {
        this.context = context;
        this.arrayList = arrayList;
    }

    @NonNull
    @Override
    public ProductAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context).inflate(R.layout.item_product, parent, false);

        return new ViewHolder(view);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        ImageView image;
        TextView name, desc, originalPrice, discountPrice;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            image = itemView.findViewById(R.id.item_product_image);
            name = itemView.findViewById(R.id.item_product_name);
            desc = itemView.findViewById(R.id.item_product_desc);
            originalPrice = itemView.findViewById(R.id.item_product_original_price);
            discountPrice = itemView.findViewById(R.id.item_product_discount_price);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull ProductAdapter.ViewHolder holder, int position) {

        holder.image.setImageResource(arrayList.get(position).getImage());

        holder.name.setText(arrayList.get(position).getName());

        holder.desc.setText(arrayList.get(position).getDesc());

        holder.originalPrice.setText("₹" + arrayList.get(position).getOriginalPrice());

        holder.discountPrice.setText("₹" + arrayList.get(position).getDiscountPrice());
    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }
}
