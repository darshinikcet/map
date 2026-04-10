package com.example.ex7;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText e1, e2;
    Button b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        e1 = findViewById(R.id.editTextText);
        e2 = findViewById(R.id.editTextText2);
        b = findViewById(R.id.button);

        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String lat = e1.getText().toString();
                String lon = e2.getText().toString();

                Intent i = new Intent(MainActivity.this, MainActivity2.class);

                Bundle bun = new Bundle();
                bun.putString("lat", lat);
                bun.putString("lon", lon);

                i.putExtras(bun);

                startActivity(i);
            }
        });
    }
}
