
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

public class SubcategoryActivity extends AppCompatActivity {

    SQLiteDatabase db;
    ArrayList<SubcategoryList> arrayList;
    RecyclerView recyclerView;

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

        recyclerView = findViewById(R.id.subcategory_recycler_view);

        db = openOrCreateDatabase("myapp.db", MODE_PRIVATE, null);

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

        String subcategoryTable = "CREATE TABLE IF NOT EXISTS subcategory(subcategoryId INTEGER PRIMARY KEY, categoryId INTEGER, subcategoryName VARCHAR(30), subcategoryImage INTEGER)";
        db.execSQL(subcategoryTable);

        for(int i = 0; i < subcategoryIdArray.length; i++) {

            String checkSubcategory = "SELECT * FROM subcategory WHERE subcategoryId='"+subcategoryIdArray[i]+"'";
            Cursor checkCursor = db.rawQuery(checkSubcategory, null);

            if(checkCursor.getCount() == 0) {
                String insertSubcategory = "INSERT INTO subcategory(subcategoryId, categoryId, subcategoryName, subcategoryImage) VALUES('"+subcategoryIdArray[i]+"', '"+categoryIdArray[i]+"', '"+subcategoryNameArray[i]+"', '"+subcategoryImageArray[i]+"')";
                db.execSQL(insertSubcategory);
            }

            checkCursor.close();
        }

        int categoryId = getIntent().getIntExtra("categoryId", 0);

        arrayList = new ArrayList<>();

        String fetchSubcategory = "SELECT * FROM subcategory WHERE categoryId='"+categoryId+"'";
        Cursor subcategory = db.rawQuery(fetchSubcategory, null);

        while(subcategory.moveToNext()) {

            SubcategoryList list = new SubcategoryList();

            list.setId(subcategory.getInt(0));
            list.setCategoryId(subcategory.getInt(1));
            list.setName(subcategory.getString(2));
            list.setImage(subcategory.getInt(3));

            arrayList.add(list);
        }

        subcategory.close();

        recyclerView.setLayoutManager(new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.HORIZONTAL));

        SubcategoryAdapter adapter = new SubcategoryAdapter(SubcategoryActivity.this, arrayList);

        recyclerView.setAdapter(adapter);
    }
}
