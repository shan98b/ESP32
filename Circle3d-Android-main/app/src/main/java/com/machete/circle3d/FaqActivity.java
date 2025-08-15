package com.machete.circle3d;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import com.machete.circle3d.adapter.FaqAdapter;

import java.util.ArrayList;
import java.util.List;

public class FaqActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private FaqAdapter faqAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_faq);
        ImageView btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                FaqActivity.super.onBackPressed();
            }
        });

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<FaqItem> faqItems = createFaqItems();

        faqAdapter = new FaqAdapter(faqItems);
        recyclerView.setAdapter(faqAdapter);
    }

    private List<FaqItem> createFaqItems() {
        List<FaqItem> faqItems = new ArrayList<>();

        faqItems.add(new FaqItem("My app does not show the file playlist menu and says it is disconnected. What do I do?", "Your phone needs to be connected to the hologram fan’s WiFi in order to show the active playlist menu. First turn on your hologram device. Then go to your WiFi settings, and connect to the WiFi named “Showcase” or ”3D”. Then go back to the Showcase Holograms App. You should now see it connected to your device, and the hologram playlist should appear."));
        faqItems.add(new FaqItem("Do you make custom holograms such as company logos?", "Yes! Contact us for custom orders. Tap the menu in the top right corner, then select Contact Us."));
        faqItems.add(new FaqItem("Can I add new holograms?", "Yes! You can add videos or photos by tapping the + button."));
        faqItems.add(new FaqItem("Can I delete holograms?", "Yes! On the Home Screen, simply slide the file name to the left then tap delete. Please note that you cannot delete a file while it is being displayed on your hologram device."));
        faqItems.add(new FaqItem("How do I convert my own pictures or videos into holograms?", "Tap the + button to upload videos or images. Note your videos and photos will look most like floating holograms if they have a black background."));
        faqItems.add(new FaqItem("Can I upload photos, videos or 3D text?", "Yes! Tap the + button to upload videos, still images, or even 3D text."));
        faqItems.add(new FaqItem("Can I use a picture or video I find online as a hologram?", "Yes! As long as the picture or video has a black background, it will upload without the background showing, and look like a floating hologram."));
        faqItems.add(new FaqItem("Where can I get videos that I can turn into holograms online?", "Showcase Hologram’s online gallery of downloadable holograms is coming soon to this app. In addition, there are many free and paid stock video sites online where you can find great content. Remember that videos with black backgrounds tend to look better on our devices."));
        faqItems.add(new FaqItem("How many hologram files can I put on my device?", "You can generally add up to 50 hologram files on a device. To add more after this, you would need to delete an existing hologram."));
        faqItems.add(new FaqItem("How long can a hologram video be?", "Generally shorter videos look better. We recommend keeping them to 1 minute or less, but you could add videos a few minutes long."));
        faqItems.add(new FaqItem("What do you recommend to get the best looking holograms?", "Generally videos with black backgrounds will look the most like floating holograms when uploaded to the device. You can add still pictures, or videos with non-black backgrounds, but they won’t give the same floating holographic effect as a video with a black background."));
        faqItems.add(new FaqItem("Can I make the app loop the same hologram?", "Yes! Tap the loop icon in the lower left corner. Once the loop function is activated, the icon will show a “1” in it. This will now loop the same hologram until you tap another file or until you turn off the loop function by tapping it again."));
        faqItems.add(new FaqItem("How do I contact you?", "Click the menu in the top right corner, then select the Contact Us button."));

        return faqItems;
    }
}

