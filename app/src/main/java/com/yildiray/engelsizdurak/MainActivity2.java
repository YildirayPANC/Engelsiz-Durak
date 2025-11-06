package com.yildiray.engelsizdurak;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import com.yildiray.engelsizdurak.databinding.ActivityMain2Binding;
import java.util.HashMap;
import java.util.Map;


public class MainActivity2 extends AppCompatActivity {
    private ActivityMain2Binding binding;
    private FirebaseAuth auth;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMain2Binding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);
        auth = FirebaseAuth.getInstance();
        Toolbar toolbar = binding.myToolbar2;
        setSupportActionBar(toolbar);

    }

    public void SignUp(View view){

        String email = binding.editTextTextEmailAddress2.getText().toString();
        String password = binding.editTextTextPassword2.getText().toString();

        if(email.equals("") || password.equals("")) {
            Toast.makeText(this, "Enter email and password", Toast.LENGTH_LONG).show();
        }else if(kontrol()){
            auth.createUserWithEmailAndPassword(email,password).addOnSuccessListener(new OnSuccessListener<AuthResult>() {
                @Override
                public void onSuccess(AuthResult authResult) {
                    dbkayit();
                    if(binding.checkBoxSofor.isChecked()){
                        Intent intent = new Intent(MainActivity2.this, DriverUserActivity.class);
                        startActivity(intent);
                        finish();
                    }else{
                        Intent intent = new Intent(MainActivity2.this, UserActivity.class);
                        startActivity(intent);
                        finish();
                    }
                }
            }).addOnFailureListener(new OnFailureListener() {
                @Override
                public void onFailure(@NonNull Exception e) {
                    Toast.makeText(MainActivity2.this, e.getLocalizedMessage(), Toast.LENGTH_LONG).show();
                }
            });
        }else{
            Toast.makeText(MainActivity2.this,"lütfen kutucukları doğru şekilde seçiniz",Toast.LENGTH_LONG).show();
        }




    }
    public void dbkayit(){
        FirebaseUser user = auth.getCurrentUser();
        if(user != null){
            String uid = user.getUid();
            String email = user.getEmail();

            String engel = "";
            String reason = "";

            if(binding.checkBoxSofor.isChecked()){
                reason = "şoför";
                engel="engelsiz";
            }
            if(binding.checkBoxgorme.isChecked()){
                reason = "engelli";
                engel="görme";
            }
            if(binding.checkBoxyurume.isChecked()){
                reason = "engelli";
                engel="yürüme";
            }
            if (binding.checkBoxyurume.isChecked() && binding.checkBoxgorme.isChecked()){
                reason = "engelli";
                engel="yürüme ve görme";
            }
            FirebaseFirestore db = FirebaseFirestore.getInstance();
            Map<String, Object> userMAp = new HashMap<>();
            userMAp.put("email",email);
            userMAp.put("engel",engel);
            userMAp.put("reason",reason);

            db.collection("users").document(uid).set(userMAp).addOnSuccessListener(new OnSuccessListener<Void>(){
                @Override
                public void onSuccess(Void unused) {
                    //Toast.makeText(MainActivity2.this,"db kayit oldu",Toast.LENGTH_LONG).show();
                }
            }).addOnFailureListener(new OnFailureListener() {
                @Override
                public void onFailure(@NonNull Exception e) {
                    Toast.makeText(MainActivity2.this,"db kayit başarısız",Toast.LENGTH_LONG).show();
                }
            });


        }






    }

    public void backActivity(View view){
        Intent intent = new Intent(MainActivity2.this, MainActivity.class);
        startActivity(intent);
        finish();
    }

    public boolean kontrol(){
        if((binding.checkBoxSofor.isChecked() && (binding.checkBoxgorme.isChecked() || binding.checkBoxyurume.isChecked())) || (!binding.checkBoxSofor.isChecked() && !binding.checkBoxgorme.isChecked() && !binding.checkBoxyurume.isChecked() && !binding.checkBoxSofor.isChecked())){
            return false;
        }else{
            return true;
        }
    }



}