package com.example.englishgrammerplus;


import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class AboutDeveloper extends Fragment {

    WebView webView;
    public static String lecture;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View myView=inflater.inflate(R.layout.fragment_about_developer, container, false);
        if (container != null) {
            container.removeAllViews();
        }
        webView=myView.findViewById(R.id.webView);


        webView.getSettings().setJavaScriptEnabled(false);
        webView.setWebViewClient(new WebViewClient());
        if (lecture != null) {
            webView.loadUrl(lecture);
        }
        return myView;
    }
}