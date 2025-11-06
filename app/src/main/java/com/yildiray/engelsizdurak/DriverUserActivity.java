package com.yildiray.engelsizdurak;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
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
import com.yildiray.engelsizdurak.databinding.ActivityDriverUserBinding;
import java.util.HashMap;
import java.util.Map;


public class DriverUserActivity extends AppCompatActivity {
    private ActivityDriverUserBinding binding;
    private FirebaseAuth auth;

    private final Map<String, Button> durakButonMap = new HashMap<>();
    private final Map<String, Handler> animasyonHandlerMap = new HashMap<>();
    private final Map<String, Runnable> animasyonRunnableMap = new HashMap<>();

    // konum satırları
    Map<String, Location> durakKonumMap = new HashMap<>();
    LocationManager locationManager;
    LocationListener locationListener;



    final double KONUM_ESIK_METRE = 20.0; // Eşleşme için mesafe eşiği


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDriverUserBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);
        auth= FirebaseAuth.getInstance();
        Toolbar toolbar = binding.myToolbar3;
        setSupportActionBar(toolbar);
        durakButonMap.put("durak1", binding.button1);
        durakButonMap.put("durak2", binding.button2);
        durakButonMap.put("durak3", binding.button3);
        durakButonMap.put("durak4", binding.button4);
        durakButonMap.put("durak5", binding.button5);
        durakButonMap.put("durak6", binding.button6);
        durakButonMap.put("durak7", binding.button7);
        durakButonMap.put("durak8", binding.button8);
        durakButonMap.put("durak9", binding.button9);
        durakButonMap.put("durak10", binding.button10);
        durakButonMap.put("durak11", binding.button11);
        durakButonMap.put("durak12", binding.button12);
        durakButonMap.put("start",binding.buttonStart);
        durakButonMap.put("finish",binding.buttonFinish);






        DatabaseReference refer = FirebaseDatabase.getInstance().getReference("bilgilendirme");
        DatabaseReference info = FirebaseDatabase.getInstance().getReference("engelliinfo");
        for (Map.Entry<String, Button> entry : durakButonMap.entrySet()) {
            String key = entry.getKey();      // Anahtar (ör. durak adı)
            Button button = entry.getValue(); // Buton
            //

            button.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    refer.child(key).setValue(false);
                    stopBlinkAnimation(key, button);
                    info.setValue("Otobüsümüz "+button.getText()+" durağına yanaşmak üzeredir bilginize");
                    button.setEnabled(false);
                }
            });

        }
        binding.buttonStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                info.setValue("Otobüsümüz "+binding.buttonStart.getText()+" başlamıştır bilginize");
            }
        });
        binding.buttonFinish.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                info.setValue("Otobüsümüz "+binding.buttonFinish.getText()+" tamamlamıştır yeni sefer için lütfen bekleyiniz");
            }
        });
        // konum satırları
        Location start = new Location("");
        start.setLatitude(40.91425547670928);
        start.setLongitude(38.445601185567455);
        durakKonumMap.put("start",start);
        Location finish = new Location("");
        finish.setLatitude(40.94485872148229);
        finish.setLongitude(38.28124836449227);
        durakKonumMap.put("finish",finish);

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

        if (ContextCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 1);
        }else {
            baslatKonumDinleme();
        }


        //--------------------------
        DatabaseReference ref = FirebaseDatabase.getInstance().getReference("bilgilendirme");
        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                stopAllAnimations();
                for (DataSnapshot child : snapshot.getChildren()){
                    String durak = child.getKey();
                    Boolean durum = child.getValue(Boolean.class);
                    Button button = durakButonMap.get(durak);

                    if (button != null && durum != null) {
                        if (durum) {
                            startBlinkAnimation(durak, button);
                            //

                            //
                        }else{
                            button.setBackgroundTintList(ColorStateList.valueOf(Color.GREEN));
                        }

                    }

                }

            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(DriverUserActivity.this,"verilere erişlemedi",Toast.LENGTH_LONG).show();
            }
        });

    }
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater menuInflater = getMenuInflater();
        menuInflater.inflate(R.menu.signout, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        if (item.getItemId() == R.id.signOutClick){
            auth.signOut();
            Intent intent = new Intent(DriverUserActivity.this,MainActivity.class);
            startActivity(intent);
            finish();
        }
        return super.onOptionsItemSelected(item);
    }

    private void startBlinkAnimation(String durakAdi,Button button) {
        if (animasyonHandlerMap.containsKey(durakAdi)) return;
        Handler handler = new Handler();
        Runnable blinkRunnable = new Runnable() {
            boolean isRed = true;

            @Override
            public void run() {
                if (isRed) {

                    button.setBackgroundTintList(ColorStateList.valueOf(Color.RED));

                } else {
                    button.setBackgroundTintList(ColorStateList.valueOf(Color.YELLOW));


                }
                isRed = !isRed;
                handler.postDelayed(this, 300);
            }
        };

        animasyonHandlerMap.put(durakAdi, handler);
        animasyonRunnableMap.put(durakAdi, blinkRunnable);
        handler.post(blinkRunnable);
    }
    private void stopBlinkAnimation(String durakAdi, Button button) {
        Handler handler = animasyonHandlerMap.get(durakAdi);
        Runnable runnable = animasyonRunnableMap.get(durakAdi);
        if (handler != null && runnable != null) {
            handler.removeCallbacks(runnable);
            animasyonHandlerMap.remove(durakAdi);
            animasyonRunnableMap.remove(durakAdi);
            button.setBackgroundTintList(ColorStateList.valueOf(Color.GREEN));
        }
    }

    private void stopAllAnimations() {
        for (Map.Entry<String, Button> entry : durakButonMap.entrySet()) {
            String durakAdi = entry.getKey();
            Button button = entry.getValue();
            stopBlinkAnimation(durakAdi, button);
        }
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
                hedefButon.setEnabled(true);
                hedefButon.performClick();

            }
        }


    }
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
