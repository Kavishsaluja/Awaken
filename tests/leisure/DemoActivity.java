package app.awaken.leisure;
public class DemoActivity extends android.app.Activity {public void onCreate(android.os.Bundle b){super.onCreate(b);android.widget.TextView t=new android.widget.TextView(this);t.setText("Leisure app opened");t.setTextSize(24);t.setGravity(android.view.Gravity.CENTER);setContentView(t);}}
