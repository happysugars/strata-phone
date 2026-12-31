package com.example.strataphone;

import android.app.Activity;
import android.os.Bundle;
import android.text.InputType;
import android.view.Menu;
import android.view.MenuItem;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    private static final String PREFS = "strata_phone";
    private static final String KEY_URL = "server_url";

    private WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String url = getSharedPreferences(PREFS, MODE_PRIVATE).getString(KEY_URL, "");
        if (url == null || url.trim().isEmpty()) {
            showSetup();
        } else {
            showWebView(url.trim());
        }
    }

    private void showSetup() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(48, 96, 48, 48);

        TextView title = new TextView(this);
        title.setText("连接 Strata 助手\n\n请在下方填入你的服务地址（例如 Cloudflare 隧道地址 https://xxx.trycloudflare.com，或局域网地址 http://电脑IP:端口），然后点「连接」。");
        root.addView(title);

        EditText input = new EditText(this);
        input.setHint("https://...");
        input.setInputType(InputType.TYPE_CLASS_TEXT);
        root.addView(input);

        Button connect = new Button(this);
        connect.setText("连接");
        connect.setOnClickListener(v -> {
            String url = input.getText().toString().trim();
            if (url.isEmpty()) {
                input.setError("地址不能为空");
                return;
            }
            getSharedPreferences(PREFS, MODE_PRIVATE).edit().putString(KEY_URL, url).apply();
            showWebView(url);
        });
        root.addView(connect);

        setContentView(root);
    }

    private void showWebView(String url) {
        webView = new WebView(this);
        WebSettings s = webView.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        webView.loadUrl(url);
        setContentView(webView);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.add(0, 1, 0, "更换服务地址");
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        showSetup();
        return true;
    }

    @Override
    protected void onDestroy() {
        if (webView != null) {
            webView.destroy();
        }
        super.onDestroy();
    }
}