package com.example.mybrowser;

import android.os.Bundle;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    WebView browser;
    EditText Link;
    Button btn_view;
    ProgressBar progressBar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        browser = findViewById(R.id.webView);
        Link = findViewById(R.id.editTextLink);
        btn_view = findViewById(R.id.btn_view);
        progressBar = findViewById(R.id.progressBar);
        browser.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onProgressChanged(WebView view, int newProgress) {
                progressBar.setProgress(newProgress);
                progressBar.setVisibility(View.VISIBLE);
                if (newProgress == 100) {
                    progressBar.setVisibility(View.GONE);
                }
            }
        });

browser.setWebViewClient(new myWebViewClient());
btn_view.setOnClickListener(new View.OnClickListener() { @Override
    public void onClick(View v) {
        String url = Link.getText().toString().trim();

        if(!url.startsWith("http://")&& !url.startsWith("https://") )
        {
            url = "https://www.google.com/search?q=" + url;
        }

        browser.getSettings().setLoadsImagesAutomatically(true);
        browser.getSettings().setJavaScriptEnabled(true);
        browser.loadUrl(url);
    }
});
    }

    private class myWebViewClient extends WebViewClient {
        @Override
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            view.loadUrl(url);
            return true;
        }

    }
}