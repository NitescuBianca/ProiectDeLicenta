package com.example.home;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

public class activity_meniu_principal extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_meniu_principal);
        ImageView brightnessButton = findViewById(R.id.brightnessButton);
    ImageView doorButton = findViewById(R.id.doorButton);
    ImageView temperatureButton = findViewById(R.id.temperatureButton);
    ImageView userRegisterButton = findViewById(R.id.userRegister);
    ImageView meUserButton = findViewById(R.id.meUser);
    ImageView bluetoothConnectionMenu = findViewById(R.id.bluetoothConnectionMenu);
        doorButton.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            doorCode();
        }
    });
        brightnessButton.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            brightnessMenu();
        }
    });
        userRegisterButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                userRegisterMenu();
            }
        });
        temperatureButton.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            temperatureShow();
        }
    });

        meUserButton.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            meUser();
        }
    });

        bluetoothConnectionMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                bluetoothConnectionMenuCode();
            }
        });
}

    private void userRegisterMenu() {
        Intent userRegisterMenu = new Intent(this, activity_registration.class);
        startActivity(userRegisterMenu);
    }

    private void bluetoothConnectionMenuCode() {
        Intent bluetoothConnectionMenuCode = new Intent(this, ConectareBluetoothTwo.class);
        startActivity(bluetoothConnectionMenuCode);
    }

    private void doorCode(){
        Intent doorCode = new Intent(this, activity_door.class);
        startActivity(doorCode);
    }
    private void temperatureShow(){
        Intent temperatureDisplay = new Intent(this, ConectareBluetoothTwo.class);
        startActivity(temperatureDisplay);
    }

    private void meUser(){
        Intent meUserIntent = new Intent(this, activity_user.class);
        startActivity(meUserIntent);
    }
    private void brightnessMenu(){
        Intent brightness = new Intent(this, ConectareBluetooth.class);
        startActivity(brightness);

    }
}