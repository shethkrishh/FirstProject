package com.example.first;

import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ProductDetailActivity extends AppCompatActivity {
    ImageView productImage, wishlist, cart_icon, cart_minus, cart_add;
    LinearLayout cart_layout;
    TextView productName, productDesc, productOriginalPrice, productDiscountPrice, cart_qty;
    Button BuyNow;


    SharedPreferences sp;

    SQLiteDatabase db;

    Boolean isWishlist = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_product_detail);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

            sp = getSharedPreferences("login", MODE_PRIVATE);


            db = openOrCreateDatabase("myapp.db", MODE_PRIVATE, null);
            String userTable = "CREATE TABLE IF NOT EXISTS user(userid INTEGER PRIMARY KEY AUTOINCREMENT, name VARCHAR(50), email VARCHAR(30), contact VARCHAR(10), password VARCHAR(20))";
            db.execSQL(userTable);

            String categoryTable = "CREATE TABLE IF NOT EXISTS category(categoryid INTEGER PRIMARY KEY AUTOINCREMENT, name VARCHAR(50), image VARCHAR)";
            db.execSQL(categoryTable);

            String subcategoryTable = "CREATE TABLE IF NOT EXISTS subcategory(subcategoryid INTEGER PRIMARY KEY AUTOINCREMENT, categoryid INTEGER, name VARCHAR(100), image VARCHAR)";
            db.execSQL(subcategoryTable);

            String productTable = "CREATE TABLE IF NOT EXISTS product(productid INTEGER PRIMARY KEY AUTOINCREMENT, subcategoryid INTEGER, name VARCHAR(100), image VARCHAR, productDesc VARCHAR, originalprice INTEGER, discountprice INTEGER)";
            db.execSQL(productTable);


            productImage = findViewById(R.id.product_detail_image);
            productName = findViewById(R.id.product_detail_name);
            productDesc = findViewById(R.id.product_detail_desc);
            productOriginalPrice = findViewById(R.id.product_detail_original_price);
            productDiscountPrice = findViewById(R.id.product_detail_after_discount_price);

            wishlist = findViewById(R.id.product_detail_wishlist);

            cart_icon = findViewById(R.id.product_detail_cart);
            cart_layout = findViewById(R.id.product_detail_cart_layout);
            cart_minus = findViewById(R.id.product_detail_cart_minus);
            cart_add = findViewById(R.id.product_detail_cart_add);
            cart_qty = findViewById(R.id.product_detail_cart_qty);

            BuyNow = findViewById(R.id.buy_now);


        productImage.setImageResource(sp.getInt("product_image", 0));
        productName.setText(sp.getString("product_name", ""));
        productDesc.setText(sp.getString("product_desc", ""));
        productOriginalPrice.setText(String.valueOf(sp.getInt("product_original_price", 0)));
        productDiscountPrice.setText(String.valueOf(sp.getInt("product_discount_price", 0)));




            wishlist.setOnClickListener(new View.OnClickListener() {

                // added (isWhislist = true) -> click -> remove
                // not added(Default) (isWihslist = false) -> click -> add
                @Override
                public void onClick(View view) {

                    // true hai -> added hai
                    if(isWishlist){
                        Toast.makeText(ProductDetailActivity.this, "Removed From Wishlist", Toast.LENGTH_SHORT).show();
                        isWishlist = false;

                        wishlist.setImageResource(R.drawable.wishlist_empty);
                    }

                    // False hai -> added nai hai
                    else{
                        Toast.makeText(ProductDetailActivity.this, "Added To Wishlist!", Toast.LENGTH_SHORT).show();
                        isWishlist = true;

                        wishlist.setImageResource(R.drawable.wishlist_fill);
                    }
                }
            });
        }
    }