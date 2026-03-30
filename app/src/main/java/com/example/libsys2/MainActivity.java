package com.example.libsys2;


import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText bookName, bookCount, bookLocation;
    Spinner bookCategory;
    Button addBookBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);

            // Attach views
            bookName = findViewById(R.id.bookName);
            bookCount = findViewById(R.id.bookCount);
            bookLocation = findViewById(R.id.bookLocation);
            bookCategory = findViewById(R.id.bookCategory);
            addBookBtn = findViewById(R.id.addBookBtn);

            addBookBtn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String name = bookName.getText().toString();
                    String count = bookCount.getText().toString();
                    String location = bookLocation.getText().toString();
                    String category = bookCategory.getSelectedItem().toString();

                    // ✅ Go to MainActivity2
                    Intent i = new Intent(getApplicationContext(), MainActivity2.class);
                    Bundle bun = new Bundle();
                    bun.putString("BOOK_NAME", name);
                    bun.putString("BOOK_COUNT", count);
                    bun.putString("BOOK_LOCATION", location);
                    bun.putString("BOOK_CATEGORY", category);
                    i.putExtras(bun);
                    startActivity(i);

                    // ✅ UI feedback
                    bookName.setTextColor(Color.BLUE);
                    bookCount.setTextColor(Color.BLUE);
                    bookLocation.setTextColor(Color.BLUE);
                    bookName.setTextSize(20);
                    addBookBtn.setBackgroundColor(Color.parseColor("#4CAF50"));

                    Toast.makeText(getApplicationContext(),
                            "SUCCESS: Book Added → " + name + " (" + category + ")",
                            Toast.LENGTH_SHORT).show();
                }
            });

            return insets;
        });
    }
}