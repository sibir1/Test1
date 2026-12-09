package com.sibir1.hellodenis;
import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.TextView;
public class MainActivity extends Activity {
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        TextView text = new TextView(this);
        text.setText("привет Денис");
        text.setGravity(Gravity.CENTER);
        text.setTextSize(32);
        text.setTextColor(Color.WHITE);
        text.setBackgroundColor(Color.rgb(22, 37, 59));
        setContentView(text);
    }
}
