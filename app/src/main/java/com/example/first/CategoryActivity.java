package com.example.first;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import java.util.ArrayList;

public class CategoryActivity extends AppCompatActivity {

    int[] idArray = {1,2,3};
    String[] nameArray = {"Electronics", "Books", "Clothes"};
    int[] imageArray = {R.drawable.electronics, R.drawable.books, R.drawable.clothes};
    SQLiteDatabase db;

    ArrayList<CategoryList> arrayList;

    RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_category);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        recyclerView = findViewById(R.id.category_recycler_view);
        db = openOrCreateDatabase("myapp.db", MODE_PRIVATE, null);
        String userTable = "CREATE TABLE IF NOT EXISTS user(userid INTEGER PRIMARY KEY AUTOINCREMENT, name VARCHAR(50), email VARCHAR(30), contact VARCHAR(10), password VARCHAR(20))";
        db.execSQL(userTable);

        String categoryTable = "CREATE TABLE IF NOT EXISTS category(categoryId INTEGER PRIMARY KEY AUTOINCREMENT, categoryName VARCHAR(20), categoryImage VARCHAR(100))";
        db.execSQL(categoryTable);


        for (int i = 0; i < idArray.length; i++) {

            String checkCategory = "SELECT * FROM category WHERE categoryId='"+idArray[i]+"'";
            Cursor checkCategoryCursor = db.rawQuery(checkCategory, null);

            if (checkCategoryCursor.getCount() == 0) {

                String insertCategory = "INSERT INTO category(categoryId, categoryName, categoryImage) VALUES('"+idArray[i]+"', '"+nameArray[i]+"', '"+imageArray[i]+"')";
                db.execSQL(insertCategory);
            }

            checkCategoryCursor.close();
        }

        arrayList = new ArrayList<>();

        String fetchCategory = "SELECT * FROM category";
        Cursor category = db.rawQuery(fetchCategory, null);

        if (category.getCount()>0){
            while (category.moveToNext()){
                CategoryList list = new CategoryList();
                list.setId(category.getInt(0));
                list.setName(category.getString(1));
                list.setImage(category.getInt(2));
                arrayList.add(list);
            }
        }

        //recyclerView.setLayoutManager(new LinearLayoutManager(CategoryActivity.this));
        //recyclerView.setLayoutManager(new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL));
        recyclerView.setLayoutManager(new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.HORIZONTAL));

        CategoryAdapter adapter = new CategoryAdapter(CategoryActivity.this, arrayList);
        recyclerView.setAdapter(adapter);

    }
}