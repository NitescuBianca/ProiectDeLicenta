package com.example.home;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;

public class activity_registration extends AppCompatActivity implements View.OnClickListener{


    private Button registerBtn;
    private ImageView userBanner;
    private ProgressBar progressBar;
    private EditText registerPassword, registerEmail, yourName;
    private FirebaseAuth mAuth;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);
        mAuth = FirebaseAuth.getInstance();
        userBanner = (ImageView) findViewById(R.id.userBanner);
        userBanner.setOnClickListener(this);

        registerBtn = (Button) findViewById(R.id.register);
        registerBtn.setOnClickListener(this);

        yourName = (EditText) findViewById(R.id.yourName);
        registerEmail = (EditText) findViewById(R.id.registerEmail);
        registerPassword = (EditText) findViewById(R.id.registerPassword);

        progressBar = (ProgressBar) findViewById(R.id.progressBar);
    }

    @Override
    public void onClick(View v) {

        switch (v.getId()){
            case R.id.userBanner:
                startActivity(new Intent(this, MainActivity.class));
                break;
            case R.id.register:
                registerUser();
                break;
    }
}

    private void registerUser() {
        String name = yourName.getText().toString().trim();
        String email = registerEmail.getText().toString().trim();
        String password = registerPassword.getText().toString().trim();



        if(name.isEmpty()){
            yourName.setError("Your name is required!");
            yourName.requestFocus();
            return;

        }

        if(email.isEmpty()){
            registerEmail.setError("Email is required!");
            registerEmail.requestFocus();
            return;

        }
        if(!Patterns.EMAIL_ADDRESS.matcher(email).matches()){
            registerEmail.setError("Please provide valid email!");
            registerEmail.requestFocus();
            return;

        }
        if(password.isEmpty()){
            registerPassword.setError("Password is required!");
            registerPassword.requestFocus();
            return;

        }
        if(password.length()<6){
            registerPassword.setError("Min password length should be 6 characters!");
            registerPassword.requestFocus();
        }
        progressBar.setVisibility(View.VISIBLE);
        mAuth.createUserWithEmailAndPassword(email, password).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                   // @SuppressLint("RestrictedApi")
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if(task.isSuccessful()){
                            User user = new User(name, email);

                            FirebaseDatabase.getInstance().getReference("Users").child(FirebaseAuth.getInstance().getCurrentUser().getUid()).setValue(user).addOnCompleteListener(new OnCompleteListener<Void>() {
                                @Override
                                public void onComplete(@NonNull Task<Void> task) {
                                    if(task.isSuccessful()){
                                        Toast.makeText(activity_registration.this, "User has been registered successfully!", Toast.LENGTH_LONG).show();
                                        progressBar.setVisibility(View.GONE);

                                        //redirect to login layout
                                    } else {
                                        Toast.makeText(activity_registration.this, "Failed to register! Try again!", Toast.LENGTH_LONG).show();

                                        progressBar.setVisibility(View.GONE);
                                    }
                                }
                            });
                        } else {
                            Toast.makeText(activity_registration.this, "Failed to register! Try again!", Toast.LENGTH_LONG).show();
                            progressBar.setVisibility(View.GONE);
                        }
                    }
                });
    }

    public static class User {

            public String name;
            public String email;

            public User(String name, String email) {

                this.name = name;
                this.email = email;
            }

    }
}