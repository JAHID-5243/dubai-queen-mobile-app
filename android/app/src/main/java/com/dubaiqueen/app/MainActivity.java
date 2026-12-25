package com.dubaiqueen.app;
import android.app.Activity;import android.os.Bundle;import android.webkit.*;import android.graphics.Color;import android.view.Window;
public class MainActivity extends Activity{private WebView w;
protected void onCreate(Bundle b){super.onCreate(b);
Window win=getWindow();win.setStatusBarColor(Color.rgb(43,10,92));win.setNavigationBarColor(Color.rgb(43,10,92));
w=new WebView(this);WebSettings s=w.getSettings();s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);s.setLoadWithOverviewMode(true);s.setUseWideViewPort(true);
w.setWebViewClient(new WebViewClient());w.loadUrl("file:///android_asset/index.html");setContentView(w);}
public void onBackPressed(){if(w!=null&&w.canGoBack())w.goBack();else super.onBackPressed();}}