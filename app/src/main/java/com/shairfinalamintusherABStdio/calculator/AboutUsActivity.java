package com.shairfinalamintusherABStdio.calculator;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AboutUsActivity extends AppCompatActivity {

    private TextView contactInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about_us);

         findViewById(R.id.contact_info).setOnClickListener(this::copyEmailToClipboard);
    }

    // Method to handle click event
    public void copyEmailToClipboard(View view) {
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("email", contactInfo.getText().toString());
        clipboard.setPrimaryClip(clip);

        // Show a toast message
        Toast.makeText(this, "Email copied to clipboard", Toast.LENGTH_SHORT).show();
    }
}