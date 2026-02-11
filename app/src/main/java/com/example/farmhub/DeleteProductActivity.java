package com.example.farmhub;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class DeleteProductActivity extends AppCompatActivity {

    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delete_product);

        databaseHelper = new DatabaseHelper(this);

        EditText idEditText = findViewById(R.id.editText_delete_id);
        Button deleteButton = findViewById(R.id.button_delete_product);

        deleteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String idStr = idEditText.getText().toString();

                if (idStr.isEmpty()) {
                    Toast.makeText(DeleteProductActivity.this, "Please fill the ID field", Toast.LENGTH_SHORT).show();
                } else {
                    int id = Integer.parseInt(idStr);

                    int result = databaseHelper.deleteProduct(id);
                    if (result > 0) {
                        Toast.makeText(DeleteProductActivity.this, "Product deleted successfully", Toast.LENGTH_SHORT).show();
                        idEditText.setText("");
                    } else {
                        Toast.makeText(DeleteProductActivity.this, "Product not found", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
    }
}