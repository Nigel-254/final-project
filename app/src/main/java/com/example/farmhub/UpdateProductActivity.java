package com.example.farmhub;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class UpdateProductActivity extends AppCompatActivity {

    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_product);

        databaseHelper = new DatabaseHelper(this);

        EditText idEditText = findViewById(R.id.editText_update_id);
        EditText quantityEditText = findViewById(R.id.editText_update_quantity);
        Button updateButton = findViewById(R.id.button_update_quantity);

        updateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String idStr = idEditText.getText().toString();
                String quantityStr = quantityEditText.getText().toString();

                if (idStr.isEmpty() || quantityStr.isEmpty()) {
                    Toast.makeText(UpdateProductActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                } else {
                    int id = Integer.parseInt(idStr);
                    int quantity = Integer.parseInt(quantityStr);

                    int result = databaseHelper.updateProductQuantity(id, quantity);
                    if (result > 0) {
                        Toast.makeText(UpdateProductActivity.this, "Product updated successfully", Toast.LENGTH_SHORT).show();
                        idEditText.setText("");
                        quantityEditText.setText("");
                    } else {
                        Toast.makeText(UpdateProductActivity.this, "Product not found", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
    }
}