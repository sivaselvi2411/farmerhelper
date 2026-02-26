package com.example.farmerhelper;

import android.app.AlertDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Spinner spCrop, spSoil, spSeason;
    TextView tvTips;
    Button btnCall, btnSMS, btnEmail;

    String officerPhone = "9876543210";
    String officerEmail = "agriculture@expert.com";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spCrop = findViewById(R.id.spCrop);
        spSoil = findViewById(R.id.spSoil);
        spSeason = findViewById(R.id.spSeason);
        tvTips = findViewById(R.id.tvTips);
        btnCall = findViewById(R.id.btnCall);
        btnSMS = findViewById(R.id.btnSMS);
        btnEmail = findViewById(R.id.btnEmail);

        // Spinner Data
        String[] crops = {"Rice", "Wheat", "Maize"};
        String[] soils = {"Loamy", "Clay", "Sandy"};
        String[] seasons = {"Monsoon", "Winter", "Summer"};

        spCrop.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, crops));
        spSoil.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, soils));
        spSeason.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, seasons));

        // Display Tips when Crop Selected
        spCrop.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, android.view.View view, int position, long id) {

                String crop = spCrop.getSelectedItem().toString();

                if(crop.equals("Rice")){
                    tvTips.setText("• Use high-yielding varieties.\n" +
                            "• Maintain proper water level.\n" +
                            "• Apply balanced fertilizers.");
                } else if(crop.equals("Wheat")){
                    tvTips.setText("• Use certified seeds.\n" +
                            "• Proper irrigation at critical stages.\n" +
                            "• Weed control is important.");
                } else {
                    tvTips.setText("• Choose drought-resistant seeds.\n" +
                            "• Ensure proper spacing.\n" +
                            "• Use nitrogen fertilizers properly.");
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // Call Button
        btnCall.setOnClickListener(v -> showConfirmDialog("Call"));

        // SMS Button
        btnSMS.setOnClickListener(v -> showConfirmDialog("SMS"));

        // Email Button
        btnEmail.setOnClickListener(v -> showConfirmDialog("Email"));
    }

    private void showConfirmDialog(String type){

        new AlertDialog.Builder(this)
                .setTitle("Confirm " + type)
                .setMessage("Do you want to " + type + " the agricultural officer?")
                .setPositiveButton(type, (dialog, which) -> {

                    if(type.equals("Call")){
                        Intent intent = new Intent(Intent.ACTION_DIAL);
                        intent.setData(Uri.parse("tel:" + officerPhone));
                        startActivity(intent);

                    } else if(type.equals("SMS")){
                        Intent intent = new Intent(Intent.ACTION_VIEW);
                        intent.setData(Uri.parse("sms:" + officerPhone));
                        intent.putExtra("sms_body","Need assistance regarding crop guidance.");
                        startActivity(intent);

                    } else {
                        Intent intent = new Intent(Intent.ACTION_SEND);
                        intent.setType("message/rfc822");
                        intent.putExtra(Intent.EXTRA_EMAIL,new String[]{officerEmail});
                        intent.putExtra(Intent.EXTRA_SUBJECT,"Crop Guidance Request");
                        startActivity(Intent.createChooser(intent,"Send Email"));
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}