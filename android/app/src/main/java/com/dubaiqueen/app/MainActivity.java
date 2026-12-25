package com.dubaiqueen.app;
import android.Manifest;
import android.app.Activity;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.Window;
import android.webkit.GeolocationPermissions;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
public class MainActivity extends Activity{
private WebView w;
protected void onCreate(Bundle b){super.onCreate(b);
Window win=getWindow();win.setStatusBarColor(Color.rgb(43,10,92));win.setNavigationBarColor(Color.rgb(43,10,92));
if(Build.VERSION.SDK_INT>=23&&checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION)!=PackageManager.PERMISSION_GRANTED){
requestPermissions(new String[]{Manifest.permission.ACCESS_FINE_LOCATION,Manifest.permission.ACCESS_COARSE_LOCATION},101);}
w=new WebView(this);WebSettings s=w.getSettings();
s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);
s.setLoadWithOverviewMode(true);s.setUseWideViewPort(true);
s.setGeolocationEnabled(true);
w.setWebViewClient(new WebViewClient());
w.setWebChromeClient(new WebChromeClient(){
public void onGeolocationPermissionsShowPrompt(String origin,GeolocationPermissions.Callback callback){
callback.invoke(origin,true,false);}});
w.loadUrl("file:///android_asset/index.html");setContentView(w);}
public void onBackPressed(){if(w!=null&&w.canGoBack())w.goBack();else super.onBackPressed();}}
