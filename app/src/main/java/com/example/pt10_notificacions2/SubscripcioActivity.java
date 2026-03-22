package com.example.pt10_notificacions2;

import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.messaging.FirebaseMessaging;

import net.vidalibarraquer.profe.notificacions.R;

public class SubscripcioActivity extends AppCompatActivity {

    private static final String TAG = "SubscripcioActivity";
    private Spinner spinnerGrups;
    private Button btnAfegir;
    private TextView tvSubscriptionStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_subscripcio);

        spinnerGrups = findViewById(R.id.spinnerGrups);
        btnAfegir = findViewById(R.id.btnAfegir);
        tvSubscriptionStatus = findViewById(R.id.tvSubscriptionStatus);

        String[] opcions = {
                "Administració i Gestió",
                "Comerç i Màrqueting",
                "Informàtica i Comunicacions",
                "Serveis a la Comunitat"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, opcions);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerGrups.setAdapter(adapter);

        btnAfegir.setOnClickListener(v -> {
            String seleccionat = spinnerGrups.getSelectedItem().toString();
            subscriureATopic(seleccionat);
        });
    }

    private void subscriureATopic(String nomGrup) {
        // Normalize topic name for Firebase (no spaces)
        String topic = nomGrup.replaceAll("\\s+", "_").toLowerCase();
        
        FirebaseMessaging.getInstance().subscribeToTopic(topic)
                .addOnCompleteListener(task -> {
                    if (!isFinishing()) {
                        String msg;
                        if (!task.isSuccessful()) {
                            msg = getString(R.string.error_subscripcio, nomGrup);
                            Log.e(TAG, "Subscription failed", task.getException());
                        } else {
                            msg = getString(R.string.subscrit_a, nomGrup);
                            Log.d(TAG, "Subscribed to " + topic);
                        }
                        tvSubscriptionStatus.setText(msg);
                        Toast.makeText(SubscripcioActivity.this, msg, Toast.LENGTH_SHORT).show();
                    }
                });
    }
}