package com.example.libsys2;
import android.os.Bundle;

import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {

    TextView displayBook;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);

            // ✅ Retrieve data from Intent
            Bundle bun = getIntent().getExtras();
            if (bun != null) {
                String name = bun.getString("BOOK_NAME");
                String count = bun.getString("BOOK_COUNT");
                String location = bun.getString("BOOK_LOCATION");
                String category = bun.getString("BOOK_CATEGORY");

                displayBook = (TextView) findViewById(R.id.displayBook);
                displayBook.setText(
                        "Book Name: " + name + "\n" + "Count: " + count + "\n" + "Location: " + location + "\n" + "Category: " + category


                );
            }

            return insets;
        });
    }
}