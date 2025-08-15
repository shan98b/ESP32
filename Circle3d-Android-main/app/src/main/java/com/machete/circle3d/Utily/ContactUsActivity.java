package com.machete.circle3d.Utily;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.media.Image;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.machete.circle3d.FaqActivity;
import com.machete.circle3d.R;

public class ContactUsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact_us);

        ImageView btnWifiSettings = (ImageView) findViewById(R.id.btnWifiSettings);
        TextView tvLink = (TextView)findViewById(R.id.tvShowcaseLink);
        ImageView btnBack = findViewById(R.id.btnBack);




        btnBack.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                ContactUsActivity.super.onBackPressed();
            }
        });

        btnWifiSettings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Settings.ACTION_WIFI_SETTINGS);
                startActivity(intent);
            }
        });


        tvLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Uri webpage = Uri.parse("https://showcase-holograms.com/contact");
                Intent intent = new Intent(Intent.ACTION_VIEW, webpage);
                startActivity(intent);
            }
        });



    }
}