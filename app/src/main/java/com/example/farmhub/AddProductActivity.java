package com.example.farmhub;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AddProductActivity extends AppCompatActivity {

    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_product);

        databaseHelper = new DatabaseHelper(this);

        EditText productNameEditText = findViewById(R.id.editText_product_name);
        EditText productQuantityEditText = findViewById(R.id.editText_product_quantity);
        Button saveButton = findViewById(R.id.button_save_product);

        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = productNameEditText.getText().toString();
                String quantityStr = productQuantityEditText.getText().toString();

                if (name.isEmpty() || quantityStr.isEmpty()) {
                    Toast.makeText(AddProductActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                } else {
                    int quantity = Integer.parseInt(quantityStr);
                    long result = databaseHelper.addProduct(name, quantity);
                    if (result != -1) {
                        Toast.makeText(AddProductActivity.this, "Product added successfully", Toast.LENGTH_SHORT).show();
                        productNameEditText.setText("");
                        productQuantityEditText.setText("");
                    } else {
                        Toast.makeText(AddProductActivity.this, "Error adding product", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
    }
}