package pl.blackscreentv;
import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.provider.Settings;
import android.widget.*;
public class MainActivity extends Activity {
 public void onCreate(Bundle b){super.onCreate(b); LinearLayout l=new LinearLayout(this); l.setOrientation(1); l.setPadding(48,48,48,48);
 TextView t=new TextView(this); t.setText("Black Screen TV\nWłącz usługę dostępności, wróć do muzyki i naciśnij niebieski przycisk. Wstecz lub niebieski przywraca obraz. Strzałki sterują muzyką. To czarny obraz, nie gwarantowane wyłączenie podświetlenia."); t.setTextSize(24); l.addView(t);
 Button a=new Button(this); a.setText("Włącz usługę dostępności"); a.setOnClickListener(v->startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))); l.addView(a); a.requestFocus(); setContentView(l); }
}