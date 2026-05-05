package com.example.home;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class activity_user extends AppCompatActivity implements View.OnClickListener{

    private FirebaseAuth mAuth;
    private TextView register, forgotPassword;
    private EditText loginEmail, loginPassword;
    private Button loginBtn;
    private ProgressBar progressBar;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user);
        register = (TextView) findViewById(R.id.register);
        register.setOnClickListener(this);
        mAuth = FirebaseAuth.getInstance();
        //Toast.makeText(activity_user.this, "Firebase connection Success",Toast.LENGTH_LONG).show();
        loginBtn = (Button) findViewById(R.id.loginBtn);
        loginBtn.setOnClickListener(this);
        loginEmail = (EditText) findViewById(R.id.loginEmail);
        loginPassword = (EditText) findViewById(R.id.loginPassword);
        progressBar = (ProgressBar) findViewById(R.id.progressBar);

        forgotPassword = (TextView) findViewById(R.id.forgotPassword);

        forgotPassword.setOnClickListener(this);
    }
    @Override
    public void onClick(View v){

        switch(v.getId()){
            case R.id.register:
                startActivity(new Intent(this, activity_registration.class));
                break;
            case R.id.loginBtn:
//                startActivity(new Intent(this, activity_meniu_principal.class));
//                break;
                userLogin();
                break;
            case R.id.forgotPassword:
                startActivity(new Intent(this, activity_forgotPass.class));
                break;

        }
    }

    private void userLogin() {

        String email = loginEmail.getText().toString().trim();
        String password = loginPassword.getText().toString().trim();
        if (email.isEmpty()) {
            loginEmail.setError("Email is required!");
            loginEmail.requestFocus();
            return;
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            loginEmail.setError("Please enter a valid email!");
            loginEmail.requestFocus();
            return;
        }
        if (password.isEmpty()) {
            loginPassword.setError("Password is required!");
            loginPassword.requestFocus();
            return;
        }
        if (password.length() < 6) {
            loginPassword.setError("Min password length is 6 characters!");
            loginPassword.requestFocus();
            return;

        }
        progressBar.setVisibility(View.VISIBLE);

        mAuth.signInWithEmailAndPassword(email, password).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
            @Override
            public void onComplete(@NonNull Task<AuthResult> task) {
                if (task.isSuccessful()) {

                    FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
                    if (user.isEmailVerified()) {
                        //redirect to user Profile
                        startActivity(new Intent(activity_user.this, activity_meniu_principal.class));
                        progressBar.setVisibility(View.GONE);


                    } else {
                        user.sendEmailVerification();
                        Toast.makeText(activity_user.this, "Check your email!", Toast.LENGTH_LONG).show();
                        progressBar.setVisibility(View.GONE);

                    }
                } else {

                    Toast.makeText(activity_user.this, "FAILED to Login!", Toast.LENGTH_LONG).show();
                    progressBar.setVisibility(View.GONE);

                }
            }
        });
    }}