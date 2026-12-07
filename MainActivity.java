package com.google.android.verifier;
import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;
public final class MainActivity extends Activity {
 @Override public void onCreate(Bundle state) {
  super.onCreate(state);
  TextView text = new TextView(this);
  text.setText("It's not verifier, it's just an empty app, not by Google");
  text.setGravity(17);
  setContentView(text);
 }
}
