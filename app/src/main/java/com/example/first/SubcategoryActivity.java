package com.example.first;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

public class SubcategoryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_subcategory);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        int[] subcategoryIdArray = {1,2,3,4,5,6,7,8,9};

        int[] categoryIdArray = {1,1,1,2,2,2,3,3,3};

        String[] subcategoryNameArray = {
                "Earbuds", "Headphones", "Mobile Phone",
                "Shirts", "Jeans", "T-shirts",
                "Fiction", "Horror", "Novel"
        };

        int[] subcategoryImageArray = {
                R.drawable.earbuds, R.drawable.headphone, R.drawable.mobile,
                R.drawable.shirt, R.drawable.jeans, R.drawable.tshirt,
                R.drawable.fiction, R.drawable.horror, R.drawable.novel
        };

        RecyclerView recyclerView;

        recyclerView = findViewById(R.id.subcategory_recycler_view);

        int categoryId = getIntent().getIntExtra("categoryId", 0);

        int count = 0;

        for(int i = 0; i < categoryIdArray.length; i++) {
            if(categoryIdArray[i] == categoryId) {
                count++;
            }
        }

        int[] idArray = new int[count];
        String[] nameArray = new String[count];
        int[] imageArray = new int[count];

        int j = 0;

        for(int i = 0; i < categoryIdArray.length; i++) {
            if(categoryIdArray[i] == categoryId) {

                idArray[j] = subcategoryIdArray[i];
                nameArray[j] = subcategoryNameArray[i];
                imageArray[j] = subcategoryImageArray[i];

                j++;
            }
        }

        recyclerView.setLayoutManager(new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.HORIZONTAL));

        SubcategoryAdapter adapter = new SubcategoryAdapter(SubcategoryActivity.this, idArray, nameArray, imageArray);

        recyclerView.setAdapter(adapter);

    }
}
