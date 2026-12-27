package com.andobas.camiones;
import android.app.Activity;
import android.os.Bundle;
import android.os.Vibrator;
import android.os.VibrationEffect;
import android.content.Context;
import android.webkit.*;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
public class MainActivity extends Activity {
 private WebView web;
 private ValueCallback<Uri[]> chooser;
 @Override public void onCreate(Bundle state) {
  super.onCreate(state);
  applyImmersive();
  web = new WebView(this);
  web.setBackgroundColor(android.graphics.Color.rgb(19,38,58));
  web.setOnApplyWindowInsetsListener((view,insets)->{
   if(android.os.Build.VERSION.SDK_INT>=28 && insets.getDisplayCutout()!=null){
    final float top=insets.getDisplayCutout().getSafeInsetTop()/getResources().getDisplayMetrics().density;
    web.post(()->web.evaluateJavascript("window.cargoSafeTop242="+top,null));
   }
   return insets;
  });
  setContentView(web);
  WebSettings s = web.getSettings();
  s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true);
  s.setAllowFileAccess(true); s.setAllowFileAccessFromFileURLs(false); s.setAllowUniversalAccessFromFileURLs(false);
  // Keep the haptic bridge available only to the bundled game.
  web.setWebViewClient(new WebViewClient(){
   @Override public void onPageFinished(WebView v, String url){
    if(android.os.Build.VERSION.SDK_INT>=28 && v.getRootWindowInsets()!=null && v.getRootWindowInsets().getDisplayCutout()!=null){
     final float top=v.getRootWindowInsets().getDisplayCutout().getSafeInsetTop()/getResources().getDisplayMetrics().density;
     v.evaluateJavascript("window.cargoSafeTop242="+top,null);
    }
    v.requestApplyInsets();
   }
   @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r) {
    return r.isForMainFrame() && !r.getUrl().toString().startsWith("file:///android_asset/");
   }
   @Override public boolean shouldOverrideUrlLoading(WebView v, String url) {
    return !url.startsWith("file:///android_asset/");
   }
  });
  web.addJavascriptInterface(new Haptics(), "CargoHaptics");
  web.setWebChromeClient(new WebChromeClient(){
   @Override public boolean onShowFileChooser(WebView v, ValueCallback<Uri[]> cb, FileChooserParams p){
    if(chooser!=null) chooser.onReceiveValue(null); chooser=cb;
    try { startActivityForResult(p.createIntent(), 12); return true; } catch(Exception e){chooser=null; return false;}
   }
  });
  web.loadUrl("file:///android_asset/index.html");
 }
 private final class Haptics {
  @JavascriptInterface public void pulse(String kind) {
   final long[] pattern;
   if ("win".equals(kind)) pattern = new long[]{0,95,65,125,75,180};
   else if ("done".equals(kind)) pattern = new long[]{0,40};
   else if ("ice".equals(kind)) pattern = new long[]{0,65};
   else if ("unload".equals(kind)) pattern = new long[]{0,55};
   else if ("purchase".equals(kind)) pattern = new long[]{0,45,50,45};
   else if ("tap".equals(kind)) pattern = new long[]{0,65};
   else return;
   runOnUiThread(()->{
    if (web==null || !hasWindowFocus()) return;
    try {
     Vibrator v=(Vibrator)getSystemService(Context.VIBRATOR_SERVICE);
     if(v==null||!v.hasVibrator())return;
     if(android.os.Build.VERSION.SDK_INT>=26) {
      int[] amplitude=new int[pattern.length];
      for(int i=1;i<pattern.length;i+=2) amplitude[i]="done".equals(kind)?VibrationEffect.DEFAULT_AMPLITUDE:("win".equals(kind)?255:220);
      v.vibrate(v.hasAmplitudeControl()?VibrationEffect.createWaveform(pattern,amplitude,-1):VibrationEffect.createWaveform(pattern,-1));
     }
     else v.vibrate(pattern,-1);
    } catch(Exception ignored){}
   });
  }
 }
 private void applyImmersive(){
  if(android.os.Build.VERSION.SDK_INT>=28){
   android.view.WindowManager.LayoutParams p=getWindow().getAttributes();
   p.layoutInDisplayCutoutMode=android.view.WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES;
   getWindow().setAttributes(p);
  }
  getWindow().setStatusBarColor(android.graphics.Color.TRANSPARENT);
  getWindow().setNavigationBarColor(android.graphics.Color.TRANSPARENT);
  getWindow().getDecorView().setSystemUiVisibility(5894);
  if(android.os.Build.VERSION.SDK_INT >= 30){
   getWindow().setDecorFitsSystemWindows(false);
   android.view.WindowInsetsController controller = getWindow().getInsetsController();
   if(controller != null){
    controller.setSystemBarsBehavior(android.view.WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE);
    controller.hide(android.view.WindowInsets.Type.systemBars());
   }
  }
 }
 @Override public void onWindowFocusChanged(boolean focused){super.onWindowFocusChanged(focused); if(focused)applyImmersive();}
 @Override protected void onActivityResult(int r,int c,Intent d){super.onActivityResult(r,c,d); if(r==12 && chooser!=null){chooser.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(c,d));chooser=null;}}
 @Override protected void onPause(){
  if(web!=null){web.evaluateJavascript("if(typeof saveRun==='function')saveRun()", null);web.onPause();}
  super.onPause();
 }
 @Override protected void onStop(){
  if(web!=null)web.evaluateJavascript("if(typeof saveRun==='function')saveRun()", null);
  super.onStop();
 }
 @Override protected void onResume(){super.onResume();if(web!=null)web.onResume();applyImmersive();}
}
