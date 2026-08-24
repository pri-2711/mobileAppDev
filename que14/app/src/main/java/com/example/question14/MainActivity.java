package com.example.question14;



import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    WebView webView;
    Button btnLoadHtml, btnLoadUrl;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        webView = findViewById(R.id.webView);
        btnLoadHtml = findViewById(R.id.btnLoadHtml);
        btnLoadUrl = findViewById(R.id.btnLoadUrl);

        // Configure WebView
        WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webView.setWebViewClient(new WebViewClient()); // ensures content loads inside WebView

        // ---- LOAD STATIC HTML ----
        btnLoadHtml.setOnClickListener(v -> {
            String htmlData = "<html>" +
                    "<head>" +
                    "<meta name='viewport' content='width=device-width, initial-scale=1.0'>" +
                    "</head>" +
                    "<body style='text-align:center; font-family:sans-serif;'>" +
                    "<h1 style='color:#1976D2;'>Welcome to My Static Web Page</h1>" +
                    "<p>This content is loaded directly from HTML code inside the app.</p>" +
                    "<a href='https://developer.android.com'>Android Developer Docs</a>" +
                    "</body></html>";

            // use loadDataWithBaseURL (better compatibility)
            webView.loadDataWithBaseURL(null, htmlData, "text/html", "UTF-8", null);
        });

        // ---- OPEN EXTERNAL WEBSITE IN BROWSER ----
        btnLoadUrl.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"));
            startActivity(intent);
        });
    }
}
