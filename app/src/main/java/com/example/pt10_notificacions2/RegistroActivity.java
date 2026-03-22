package com.example.pt10_notificacions2;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.messaging.FirebaseMessaging;

import net.vidalibarraquer.profe.notificacions.R;

public class RegistroActivity extends AppCompatActivity {

    private static final String TAG = "RegistroActivity";
    private TextView tvStatus;
    private ProgressBar progressBar;
    private Button btnGoToSubscription;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);

        tvStatus = findViewById(R.id.tvStatus);
        progressBar = findViewById(R.id.progressBar);
        btnGoToSubscription = findViewById(R.id.btnGoToSubscription);

        btnGoToSubscription.setOnClickListener(v -> {
            Intent intent = new Intent(RegistroActivity.this, SubscripcioActivity.class);
            startActivity(intent);
        });

        registrarFirebase();
    }

    private void registrarFirebase() {
        FirebaseMessaging.getInstance().getToken()
            .addOnCompleteListener(task -> {
                if (!isFinishing()) {
                    progressBar.setVisibility(View.GONE);
                    if (!task.isSuccessful()) {
                        Log.w(TAG, "Fetching FCM registration token failed", task.getException());
                        String errorMsg = task.getException() != null ? task.getException().getMessage() : "Unknown error";
                        tvStatus.setText(getString(R.string.error_registre, errorMsg));
                        return;
                    }

                    // Get new FCM registration token
                    String token = task.getResult();

                    // Log and toast
                    Log.d(TAG, "Token obtingut: " + token);
                    tvStatus.setText(R.string.registrat_correctament);
                    btnGoToSubscription.setVisibility(View.VISIBLE);
                    Toast.makeText(RegistroActivity.this, R.string.token_obtingut, Toast.LENGTH_SHORT).show();
                }
            });
    }
}