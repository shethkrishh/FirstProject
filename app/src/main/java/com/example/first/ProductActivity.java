
package com.example.first;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import java.util.ArrayList;

public class ProductActivity extends AppCompatActivity {

    SQLiteDatabase db;
    ArrayList<ProductList> arrayList;
    RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_product);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        recyclerView = findViewById(R.id.product_recycler_view);

        db = openOrCreateDatabase("myapp.db", MODE_PRIVATE, null);

        int[] prodId = {1,2,3,4,5,6,7,8,9};

        // 1 = Earbuds, 2 = Headphones, 3 = Mobile Phone
        int[] subId = {1,1,1,3,3,3,2,2,2};

        String[] name = {
                "Noise Aura", "Boat 120", "Airpodes Pro",
                "One Plus", "Redmi", "Sony",
                "Noise Headphone", "Airpodes Max", "Sony Headphone"
        };

        int[] image = {
                R.drawable.noiseaura, R.drawable.boat120, R.drawable.airpodspro2,
                R.drawable.oneplus, R.drawable.redmi, R.drawable.sony,
                R.drawable.noise, R.drawable.airpods_max, R.drawable.sony_headphones
        };

        String[] prodDesc = {
                "Noise Aura Prod Description", "Boat 120 Prod Description",
                "Airpodes Pro Prod Description", "One Plus Prod Description",
                "Redmi Prod Description", "Sony Prod Description",
                "Noise Headphone Prod Description", "Airpodes Max Prod Description",
                "Sony Headphone Prod Description"
        };

        int[] originalPrice = {1000,2000,3000,4000,5000,6000,7000,8000,9000};

        int[] discountPrice = {800,1800,2800,3800,4800,5800,6800,7800,8800};

        String productTable = "CREATE TABLE IF NOT EXISTS product(prodId INTEGER PRIMARY KEY, subId INTEGER, name VARCHAR(50), image INTEGER, prodDesc VARCHAR(100), originalPrice INTEGER, discountPrice INTEGER)";

        db.execSQL(productTable);

        for(int i = 0; i < prodId.length; i++) {

            String checkProduct = "SELECT * FROM product WHERE prodId='"+prodId[i]+"'";
            Cursor checkCursor = db.rawQuery(checkProduct, null);

            if(checkCursor.getCount() == 0) {

                String insertProduct = "INSERT INTO product(prodId, subId, name, image, prodDesc, originalPrice, discountPrice) VALUES('"+prodId[i]+"', '"+subId[i]+"', '"+name[i]+"', '"+image[i]+"', '"+prodDesc[i]+"', '"+originalPrice[i]+"', '"+discountPrice[i]+"')";

                db.execSQL(insertProduct);
            }

            checkCursor.close();
        }

        int subcategoryId = getIntent().getIntExtra("subcategoryId", 0);

        arrayList = new ArrayList<>();

        String fetchProduct = "SELECT * FROM product WHERE subId='"+subcategoryId+"'";

        Cursor product = db.rawQuery(fetchProduct, null);

        while(product.moveToNext()) {

            ProductList list = new ProductList();

            list.setId(product.getInt(0));
            list.setSubId(product.getInt(1));
            list.setName(product.getString(2));
            list.setImage(product.getInt(3));
            list.setDesc(product.getString(4));
            list.setOriginalPrice(product.getInt(5));
            list.setDiscountPrice(product.getInt(6));

            arrayList.add(list);
        }

        product.close();

        recyclerView.setLayoutManager(new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.HORIZONTAL));

        ProductAdapter adapter = new ProductAdapter(ProductActivity.this, arrayList);

        recyclerView.setAdapter(adapter);
    }
}
