package com.example.actioncalllab; // ⚠️ ensure this matches your package

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText edtPhone;
    Button btnCall;

    private static final int CALL_PERMISSION_REQUEST = 101;
    private String phoneNumber; // store number for retry

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtPhone = findViewById(R.id.edtPhone);
        btnCall = findViewById(R.id.btnCall);

        btnCall.setOnClickListener(v -> handleCall());
    }

    private void handleCall() {

        phoneNumber = edtPhone.getText().toString().trim();

        // ✅ Test 1: Empty number
        if (phoneNumber.isEmpty()) {
            Toast.makeText(this,
                    "Please enter a phone number.",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        // Malaysia country code
        if (phoneNumber.startsWith("0")) {
            phoneNumber = "+60" + phoneNumber.substring(1);
        }

        // ✅ Test 2: First-time permission request
        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.CALL_PHONE)
                != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.CALL_PHONE},
                    CALL_PERMISSION_REQUEST
            );
        } else {
            startCall();
        }
    }

    private void startCall() {
        Intent intent = new Intent(Intent.ACTION_CALL);
        intent.setData(Uri.parse("tel:" + phoneNumber));
        startActivity(intent);
    }

    // ✅ Test 3 & Test 4
    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           String[] permissions,
                                           int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == CALL_PERMISSION_REQUEST) {

            if (grantResults.length > 0
                    && grantResults[0] == PackageManager.PERMISSION_GRANTED) {

                // ✅ Test 3: Permission granted
                startCall();

            } else {
                // ✅ Test 4: Permission denied
                Toast.makeText(this,
                        "CALL_PHONE permission denied.",
                        Toast.LENGTH_SHORT).show();
            }
        }
    }
}
