
package com.example.implicitintents;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ShareCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        EditText websiteEditText = findViewById(R.id.websiteEditText);
        Button openWebsiteButton = findViewById(R.id.openWebsiteButton);

        openWebsiteButton.setOnClickListener(v -> {
            String url = websiteEditText.getText().toString().trim();
            if (url.isEmpty()) return;


            if (!url.startsWith("http://") && !url.startsWith("https://")) {
                url = "https://" + url;
            }

            Uri webpage = Uri.parse(url);
            Intent intent = new Intent(Intent.ACTION_VIEW, webpage);

            if (intent.resolveActivity(getPackageManager()) != null) {
                startActivity(intent);
            }
        });


        EditText locationEditText = findViewById(R.id.locationEditText);
        Button openLocationButton = findViewById(R.id.openLocationButton);

        openLocationButton.setOnClickListener(v -> {
            String loc = locationEditText.getText().toString().trim();
            if (loc.isEmpty()) return;

            Uri addressUri = Uri.parse("geo:0,0?q=" + loc);
            Intent intent = new Intent(Intent.ACTION_VIEW, addressUri);

            if (intent.resolveActivity(getPackageManager()) != null) {
                startActivity(intent);
            }
        });


        EditText textEditText = findViewById(R.id.shareTextEditText);
        Button shareTextButton = findViewById(R.id.shareTextButton);

        shareTextButton.setOnClickListener(v -> {
            String txt = textEditText.getText().toString().trim();
            if (txt.isEmpty()) return;

            ShareCompat.IntentBuilder.from(this)
                    .setType("text/plain")
                    .setChooserTitle("Share this text with:")
                    .setText(txt)
                    .startChooser();
        });
    }
}