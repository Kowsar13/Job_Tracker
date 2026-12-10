package app.jobs;
import android.app.*;import android.os.*;import android.webkit.*;import android.content.*;import android.net.Uri;
public class Main extends Activity{
 WebView w;
 public void onCreate(Bundle b){super.onCreate(b);setTheme(android.R.style.Theme_Material_Light_NoActionBar);
  w=new WebView(this);w.getSettings().setJavaScriptEnabled(true);w.getSettings().setDomStorageEnabled(true);
  w.setWebChromeClient(new WebChromeClient());w.addJavascriptInterface(this,"App");setContentView(w);w.loadUrl("file:///android_asset/index.html");
  if(Build.VERSION.SDK_INT>=33)requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"},1);}
 @JavascriptInterface public void schedule(String j){getSharedPreferences("r",0).edit().putString("j",j).apply();Alarm.set(this,j);}
}
