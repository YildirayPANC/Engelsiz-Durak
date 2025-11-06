package com.yildiray.engelsizdurak;
//hackathon
import android.content.Intent;

import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import com.yildiray.engelsizdurak.databinding.ActivityMainBinding;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private FirebaseAuth auth;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);
        auth = FirebaseAuth.getInstance();
        Toolbar toolbar = binding.myToolbar;
        setSupportActionBar(toolbar);
        FirebaseUser user = auth.getCurrentUser();

        if(user != null){
            String uid = user.getUid();
            FirebaseFirestore db = FirebaseFirestore.getInstance();
            db.collection("users").document(uid).get().addOnSuccessListener(documentSnapshot -> {
                if(documentSnapshot.exists()) {
                    String reason = documentSnapshot.getString("reason");
                    if (reason.equals("şoför")) {
                        Intent intent = new Intent(MainActivity.this, DriverUserActivity.class);
                        startActivity(intent);
                        finish();
                    } else {
                        Intent intent = new Intent(MainActivity.this, UserActivity.class);
                        startActivity(intent);
                        finish();
                    }
                }else{
                    Toast.makeText(MainActivity.this,"kullanıcı verisi bulunamadı",Toast.LENGTH_LONG).show();
                }
            }).addOnFailureListener(e -> {
                Toast.makeText(MainActivity.this,"kullanıcı verisi alınırken hata oluştu",Toast.LENGTH_LONG).show();
            });
        }


    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {


        MenuInflater menuInflater = getMenuInflater();
        menuInflater.inflate(R.menu.mainmenu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        if (item.getItemId() == R.id.signUpMenu){
            Intent intent = new Intent(MainActivity.this,MainActivity2.class);
            startActivity(intent);

        }


        return super.onOptionsItemSelected(item);
    }

    public void signIn(View view){
        String email = binding.editTextTextEmailAddress.getText().toString();
        String password = binding.editTextTextPassword.getText().toString();

        if(email.equals("") || password.equals("")) {
            Toast.makeText(this, "Enter email and password", Toast.LENGTH_LONG).show();
        }else{
            auth.signInWithEmailAndPassword(email,password).addOnSuccessListener(new OnSuccessListener<AuthResult>() {
                @Override
                public void onSuccess(AuthResult authResult) {
                    FirebaseUser user = auth.getCurrentUser();

                    if(user != null){
                        String uid = user.getUid();
                        FirebaseFirestore db = FirebaseFirestore.getInstance();
                        db.collection("users").document(uid).get().addOnSuccessListener(documentSnapshot -> {
                            if(documentSnapshot.exists()) {
                                String reason = documentSnapshot.getString("reason");
                                if (reason.equals("şoför")) {
                                    Intent intent = new Intent(MainActivity.this, DriverUserActivity.class);
                                    startActivity(intent);
                                    finish();
                                } else {
                                    Intent intent = new Intent(MainActivity.this, UserActivity.class);
                                    startActivity(intent);
                                    finish();
                                }
                            }else{
                                Toast.makeText(MainActivity.this,"kullanıcı verisi bulunamadı",Toast.LENGTH_LONG).show();
                            }
                        }).addOnFailureListener(e -> {
                            Toast.makeText(MainActivity.this,"kullanıcı verisi alınırken hata oluştu",Toast.LENGTH_LONG).show();
                        });

                    }

                }
            }).addOnFailureListener(new OnFailureListener() {
                @Override
                public void onFailure(@NonNull Exception e) {
                    Toast.makeText(MainActivity.this, e.getLocalizedMessage(), Toast.LENGTH_LONG).show();
                }
            });
        }
    }

}