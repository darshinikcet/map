package com.example.ex7;

import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {

    WebView web;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);

        Bundle b = getIntent().getExtras();

        String lat = "";
        String lon = "";

        if (b != null) {
            lat = b.getString("lat");
            lon = b.getString("lon");
        }

        web = findViewById(R.id.WebView);

        WebSettings webSettings = web.getSettings();
        webSettings.setJavaScriptEnabled(true);

        web.setWebViewClient(new WebViewClient());

        web.loadUrl("https://www.google.com/maps/@" + lat + "," + lon + ",16z");
    }
}
