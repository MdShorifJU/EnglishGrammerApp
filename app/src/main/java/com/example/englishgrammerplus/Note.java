package com.example.englishgrammerplus;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.webkit.URLUtil;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class Note extends AppCompatActivity {

    private WebView webView;
    private ProgressBar loading;
    public static String onlineUrl = "";

    @SuppressLint("SetJavaScriptEnabled")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_note);


        Window window = getWindow();
        window.setStatusBarColor(ContextCompat.getColor(Note.this, R.color.main_color2));
        window.setNavigationBarColor(ContextCompat.getColor(Note.this, R.color.main_color));
        webView = findViewById(R.id.webView);
        loading = findViewById(R.id.loading);

        Intent intent = getIntent();
        String lecturePdf = intent.getStringExtra("lecturePdf");

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(true);
        settings.setDomStorageEnabled(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setCacheMode(WebSettings.LOAD_DEFAULT);


        webView.setWebViewClient(new WebViewClient() {

            @Override
            public void onPageStarted(WebView view, String url, android.graphics.Bitmap favicon) {
                loading.setVisibility(ProgressBar.VISIBLE);
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                loading.setVisibility(ProgressBar.GONE);
            }

            @Override
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                if (request.isForMainFrame()) {
                    loading.setVisibility(View.GONE);
                    showServerErrorDialog();
                }
            }

            @Override
            public void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
                if (request.isForMainFrame()) {
                    loading.setVisibility(ProgressBar.GONE);
                    showServerErrorDialog();
                }
            }
        });

        if (lecturePdf != null && !lecturePdf.isEmpty()) {
            webView.loadUrl(lecturePdf);

        } else if (onlineUrl != null && !onlineUrl.isEmpty() && URLUtil.isValidUrl(onlineUrl)) {
            if (isInternetConnected()) {
                webView.loadUrl(onlineUrl);
            } else {
                showAlertDialog("No Internet Connection");
            }

        } else {
            showAlertDialog("No content available to display");
        }
    }


    @SuppressLint("GestureBackNavigation")
    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    protected void onDestroy() {
        if (webView != null) {
            webView.loadUrl("about:blank");
            webView.clearHistory();
            webView.removeAllViews();
            webView.destroy();
            webView = null;
        }
        super.onDestroy();
    }

    private boolean isInternetConnected() {
        ConnectivityManager cm = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        if (cm != null) {
            NetworkCapabilities capabilities = cm.getNetworkCapabilities(cm.getActiveNetwork());
            return capabilities != null &&
                    (capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ||
                            capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) ||
                            capabilities.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET));
        }
        return false;
    }


    private void showServerErrorDialog() {

        String message =
                "⚠ Server Loading Problem\n\n" +
                        "Sorry for the inconvenience.\n" +
                        "We are unable to load the content right now.\n" +
                        "Please try again after some time.\n\n" +

                        "⚠ সার্ভার লোডিং সমস্যা\n\n" +
                        "দুঃখিত, এই মুহূর্তে সার্ভার থেকে ডাটা লোড করা যাচ্ছে না।\n" +
                        "অনুগ্রহ করে কিছু সময় পরে আবার চেষ্টা করুন।";

        TextView title = new TextView(Note.this);
        title.setText("Server Error");
        title.setGravity(Gravity.CENTER);
        title.setPadding(20, 30, 20, 30);
        title.setTextSize(20);
        title.setTypeface(null, Typeface.BOLD);

        AlertDialog.Builder builder = new AlertDialog.Builder(Note.this);
        builder.setCustomTitle(title);
        builder.setMessage(message);
        builder.setCancelable(false);

        builder.setPositiveButton("OK", (dialog, which) -> dialog.dismiss());

        builder.show();
    }

    public void showAlertDialog(String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(Note.this);
        builder.setTitle("Notice");
        builder.setMessage(message);
        builder.setCancelable(false);

        builder.setPositiveButton("Back", (dialog, which) -> {
            dialog.dismiss();
            Note.this.finish();
        });

        builder.show();
    }
}
