package com.yaad.app;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.graphics.Color;
import android.content.Intent;
import android.provider.MediaStore;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    
    private TextView tvUsername, tvDiamonds;
    private Button btnRecord, btnUpload, btnLive, btnProfile;
    private LinearLayout videoContainer;
    private int diamondCount = 50;
    private int videoCount = 0;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        initializeViews();
        setupClickListeners();
        startAppAnimation();
        
        // Welcome message with username
        String welcomeMsg = "🪄 Welcome to Y A A D, Hero!";
        Toast.makeText(this, welcomeMsg, Toast.LENGTH_LONG).show();
    }
    
    private void initializeViews() {
        tvUsername = findViewById(R.id.tv_username);
        tvDiamonds = findViewById(R.id.tv_diamonds);
        btnRecord = findViewById(R.id.btn_record);
        btnUpload = findViewById(R.id.btn_upload);
        btnLive = findViewById(R.id.btn_live);
        btnProfile = findViewById(R.id.btn_profile);
        videoContainer = findViewById(R.id.video_container);
        
        // Set user data
        tvUsername.setText("🚀 YAAD_User");
        updateDiamondCount();
    }
    
    private void setupClickListeners() {
        // RECORD BUTTON - With cool animation effect
        btnRecord.setOnClickListener(v -> {
            showCoolToast("🎥 Recording Studio Opening...", "#FF0080");
            btnRecord.setText("🔴 RECORDING");
            btnRecord.setBackgroundColor(Color.parseColor("#FF0000"));
            
            // 2 second baad reset ho jayega
            btnRecord.postDelayed(() -> {
                btnRecord.setText("🎥 RECORD");
                btnRecord.setBackgroundColor(Color.parseColor("#FF0080"));
                videoCount++;
                updateVideoStats();
                showCoolToast("✅ Video Recorded! Total: " + videoCount, "#00FF00");
            }, 2000);
        });
        
        // UPLOAD BUTTON - File picker simulation
        btnUpload.setOnClickListener(v -> {
            showCoolToast("📁 Opening Gallery...", "#0080FF");
            simulateFileUpload();
        });
        
        // LIVE BUTTON - Live streaming simulation
        btnLive.setOnClickListener(v -> {
            showCoolToast("🔴 LIVE Starting... Get Ready!", "#FF0000");
            btnLive.setText("🔴 LIVE NOW");
            simulateLiveStream();
        });
        
        // PROFILE BUTTON - Profile section
        btnProfile.setOnClickListener(v -> {
            showCoolToast("👤 Opening Your Profile...", "#800080");
            simulateProfileView();
        });
    }
    
    private void startAppAnimation() {
        // Welcome animation
        tvUsername.setScaleX(0.5f);
        tvUsername.setScaleY(0.5f);
        tvUsername.animate()
                 .scaleX(1.0f)
                 .scaleY(1.0f)
                 .setDuration(1000)
                 .start();
    }
    
    private void simulateFileUpload() {
        new Thread(() -> {
            try {
                // Upload simulation - 3 seconds
                for (int i = 1; i <= 3; i++) {
                    final int progress = i;
                    runOnUiThread(() -> {
                        btnUpload.setText("📤 Uploading " + progress + "/3");
                    });
                    Thread.sleep(1000);
                }
                
                runOnUiThread(() -> {
                    btnUpload.setText("📁 UPLOAD");
                    videoCount++;
                    updateVideoStats();
                    diamondCount += 5; // Upload bonus
                    updateDiamondCount();
                    showCoolToast("🎉 Upload Successful! +5 💎", "#00FF00");
                });
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }
    
    private void simulateLiveStream() {
        new Thread(() -> {
            try {
                // Live stream simulation - 5 seconds
                for (int i = 5; i > 0; i--) {
                    final int secondsLeft = i;
                    runOnUiThread(() -> {
                        btnLive.setText("🔴 LIVE " + secondsLeft + "s");
                    });
                    Thread.sleep(1000);
                }
                
                runOnUiThread(() -> {
                    btnLive.setText("📡 GO LIVE");
                    diamondCount += 20; // Live stream bonus
                    updateDiamondCount();
                    showCoolToast("🔥 Live Stream Complete! +20 💎", "#FF0080");
                });
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }
    
    private void simulateProfileView() {
        // Profile view simulation
        String profileInfo = "🌟 Level: 5\n📹 Videos: " + videoCount + "\n💎 Diamonds: " + diamondCount;
        showCoolToast(profileInfo, "#800080");
    }
    
    private void updateDiamondCount() {
        tvDiamonds.setText("💎 " + diamondCount);
    }
    
    private void updateVideoStats() {
        TextView tvVideos = findViewById(R.id.tv_videos);
        if (tvVideos != null) {
            tvVideos.setText(videoCount + "\nVideos");
        }
    }
    
    private void showCoolToast(String message, String color) {
        Toast toast = Toast.makeText(this, message, Toast.LENGTH_SHORT);
        View toastView = toast.getView();
        toastView.setBackgroundColor(Color.parseColor(color));
        TextView toastText = toastView.findViewById(android.R.id.message);
        toastText.setTextColor(Color.WHITE);
        toastText.setPadding(20, 10, 20, 10);
        toast.show();
    }
    
    // App ko band karne par message
    @Override
    protected void onDestroy() {
        super.onDestroy();
        Toast.makeText(this, "👋 Thanks for using Y A A D!", Toast.LENGTH_SHORT).show();
    }
}