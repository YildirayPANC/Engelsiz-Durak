package com.yildiray.engelsizdurak;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.yildiray.engelsizdurak.databinding.ActivityUserBinding;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;






public class UserActivity extends AppCompatActivity {
    private ActivityUserBinding binding;
    private FirebaseAuth auth;
    private TextToSpeech tts;
    public TextView textView;
    //public Button speakButon;
    public Button buttonspk;

    // konum için yazılan satırlar
    private final Map<String, Button> durakButonMap = new HashMap<>();
    LocationManager locationManager;
    LocationListener locationListener;



    final double KONUM_ESIK_METRE = 20.0; // Eşleşme için mesafe eşiği

    Map<String, Location> durakKonumMap = new HashMap<>();



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityUserBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);
        auth= FirebaseAuth.getInstance();
        Toolbar toolbar = binding.myToolbar4;
        setSupportActionBar(toolbar);
        buttonspk = binding.tssSpeakButton;
        buttonspk.setOnClickListener(v -> {
            String text = buttonspk.getText().toString();
            tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, null);
        });
        buttonspk.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#000000")));
        // konum için yazılan satırlar
        durakButonMap.put("durak1", binding.durakOne);
        durakButonMap.put("durak2", binding.durakTwo);
        durakButonMap.put("durak3",binding.durakThree);
        durakButonMap.put("durak4",binding.durakFour);
        durakButonMap.put("durak5",binding.durakFive);
        durakButonMap.put("durak6",binding.durakSix);
        durakButonMap.put("durak7",binding.durakSeven);
        durakButonMap.put("durak8",binding.durakEight);
        durakButonMap.put("durak9",binding.durakNine);
        durakButonMap.put("durak10",binding.durakTen);
        durakButonMap.put("durak11",binding.durakEleven);
        durakButonMap.put("durak12",binding.durakTwelve);



        DatabaseReference refer = FirebaseDatabase.getInstance().getReference("bilgilendirme");
        for (Map.Entry<String, Button> entry : durakButonMap.entrySet()) {
            String key = entry.getKey();      // Anahtar (ör. durak adı)
            Button button = entry.getValue(); // Buton
            //

            button.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    refer.child(key).setValue(true);
                }
            });

        }


        // Hedef konumlar
        Location adaHastanesi = new Location("");
        adaHastanesi.setLatitude(40.91334642210749);
        adaHastanesi.setLongitude(38.44429747188299);
        durakKonumMap.put("durak1",adaHastanesi);

        Location sanayi = new Location("");
        sanayi.setLatitude(40.91158171538086);
        sanayi.setLongitude(38.43236461993367);
        durakKonumMap.put("durak2",sanayi);

        Location sutlasYeniYol = new Location("");
        sutlasYeniYol.setLatitude(40.915823214490906);
        sutlasYeniYol.setLongitude(38.419991424794276);
        durakKonumMap.put("durak3",sutlasYeniYol);

        Location sokakBasicinarlar = new Location("");
        sokakBasicinarlar.setLatitude(40.915280822914895);
        sokakBasicinarlar.setLongitude(38.41108286779216);
        durakKonumMap.put("durak4",sokakBasicinarlar);

        Location malPazari = new Location("");
        malPazari.setLatitude(40.917086029644686);
        malPazari.setLongitude(38.397289751191025);
        durakKonumMap.put("durak5",malPazari);

        Location hukumetKonagi = new Location("");
        hukumetKonagi.setLatitude(40.92146789779985);
        hukumetKonagi.setLongitude(38.393904803435944);
        durakKonumMap.put("durak6",hukumetKonagi);

        Location devletHastanesi = new Location("");
        devletHastanesi.setLatitude(40.908479487255676);
        devletHastanesi.setLongitude(38.36658357558172);
        durakKonumMap.put("durak7",devletHastanesi);

        Location terminal = new Location("");
        terminal.setLatitude(40.917509238422674);
        terminal.setLongitude(38.32764727037464);
        durakKonumMap.put("durak8",terminal);

        Location uni = new Location("");
        uni.setLatitude(40.9140611675674);
        uni.setLongitude(38.323872878467526);
        durakKonumMap.put("durak9",uni);

        Location yaliKoy = new Location("");
        yaliKoy.setLatitude(40.92383999475052);
        yaliKoy.setLongitude(38.31653766952225);
        durakKonumMap.put("durak10",yaliKoy);

        Location bulancakDuragi = new Location("");
        bulancakDuragi.setLatitude(40.932677887835);
        bulancakDuragi.setLongitude(38.306520955075776);
        durakKonumMap.put("durak11",bulancakDuragi);

        Location debboy = new Location("");
        debboy.setLatitude(40.94407725083403);
        debboy.setLongitude(38.28323942799823);
        durakKonumMap.put("durak12",debboy);

        locationManager = (LocationManager) getSystemService(LOCATION_SERVICE);
        locationListener = new LocationListener() {
            @Override
            public void onLocationChanged(@NonNull Location location) {
                kontrolEtVeTikla(location);
            }
        };

        // Konum izni kontrolü
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 1);
        } else {
            baslatKonumDinleme();
        }


        tts = new TextToSpeech(getApplicationContext(), new TextToSpeech.OnInitListener() {
            @Override
            public void onInit(int status) {
                if (status == TextToSpeech.SUCCESS) {
                    // Türkçe dili ayarla
                    int result = tts.setLanguage(new Locale("tr", "TR"));

                    if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                        // Dil desteklenmiyor
                        buttonspk.setEnabled(false);
                    } else {
                        buttonspk.setEnabled(true);
                    }
                }
            }
        });

        DatabaseReference info = FirebaseDatabase.getInstance().getReference("engelliinfo");
        info.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if(snapshot.exists()){
                    String mesaj = snapshot.getValue(String.class);
                    buttonspk.setText(mesaj);
                    buttonspk.performClick();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(UserActivity.this,"Veri çekme hatası",Toast.LENGTH_LONG).show();
            }
        });

    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater menuInflater = getMenuInflater();
        menuInflater.inflate(R.menu.signout, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        if (item.getItemId() == R.id.signOutClick){
            auth.signOut();
            Intent intent = new Intent(UserActivity.this,MainActivity.class);
            startActivity(intent);
            finish();
        }


        return super.onOptionsItemSelected(item);
    }


    protected void onDestroy() {
        // TTS'i durdur ve kapat
        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }
        super.onDestroy();
    }
    private void baslatKonumDinleme() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, 1000, 1, locationListener);
        }
    }

    private void kontrolEtVeTikla(Location currentLocation) {
        String enYakinDurak =null;
        float enKisaMesafe = Float.MAX_VALUE;

        for (Map.Entry<String, Location> entry : durakKonumMap.entrySet()) {
            float mesafe = currentLocation.distanceTo(entry.getValue());

            if (mesafe < enKisaMesafe) {
                enKisaMesafe = mesafe;
                enYakinDurak = entry.getKey();
            }
        }

        if (enKisaMesafe <= KONUM_ESIK_METRE && enYakinDurak != null) {
            Button hedefButon = durakButonMap.get(enYakinDurak);
            if (hedefButon != null) {
                hedefButon.performClick();

            }
        }

    }

    // İzin sonucu
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 1 && grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            baslatKonumDinleme();
        } else {
            Toast.makeText(this, "Konum izni gerekli", Toast.LENGTH_SHORT).show();
        }
    }

}