package com.example.farmhub;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class ViewProductsActivity extends AppCompatActivity {

    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_products);

        databaseHelper = new DatabaseHelper(this);
        ListView productsListView = findViewById(R.id.listView_products);

        ArrayList<String> productList = new ArrayList<>();
        Cursor cursor = databaseHelper.getAllProducts();

        if (cursor.getCount() == 0) {
            Toast.makeText(this, "No products found", Toast.LENGTH_SHORT).show();
        } else {
            while (cursor.moveToNext()) {
                int id = cursor.getInt(0);
                String name = cursor.getString(1);
                int quantity = cursor.getInt(2);
                productList.add("ID: " + id + ", Name: " + name + ", Quantity: " + quantity);
            }
            ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, productList);
            productsListView.setAdapter(adapter);
        }
    }
}