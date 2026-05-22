package com.example.barusinemaapp;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Spinner spinnerFilmler, spinnerSeanslar;
    CheckBox chkGozluk, chkMisir, chkKola;
    Switch switchOgrenci;
    EditText txtBiletAdet;
    Button btnBiletKes;

    LinearLayout kartBiletOzeti;
    TextView lblOzetFilm, lblOzetSeans, lblOzetEkstralar, lblOzetIndirim, lblOzetTutar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Buradaki kırmızı çizgi için aşağıya bak!

        spinnerFilmler = findViewById(R.id.spinnerFilmler);
        spinnerSeanslar = findViewById(R.id.spinnerSeanslar);
        chkGozluk = findViewById(R.id.chkGozluk);
        chkMisir = findViewById(R.id.chkMisir);
        chkKola = findViewById(R.id.chkKola);
        switchOgrenci = findViewById(R.id.switchOgrenci);
        txtBiletAdet = findViewById(R.id.txtBiletAdet);
        btnBiletKes = findViewById(R.id.btnBiletKes);

        kartBiletOzeti = findViewById(R.id.kartBiletOzeti);
        lblOzetFilm = findViewById(R.id.lblOzetFilm);
        lblOzetSeans = findViewById(R.id.lblOzetSeans);
        lblOzetEkstralar = findViewById(R.id.lblOzetEkstralar);
        lblOzetIndirim = findViewById(R.id.lblOzetIndirim);
        lblOzetTutar = findViewById(R.id.lblOzetTutar);

        String[] filmler = {"Uglies 🚀", "The Matrix 🕶️", "Divergent 🧬", "Hunger Games 🏹"};
        ArrayAdapter<String> filmAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, filmler);
        spinnerFilmler.setAdapter(filmAdapter);

        String[] seanslar = {"13:30", "16:45", "19:30", "22:15"};
        ArrayAdapter<String> seansAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, seanslar);
        spinnerSeanslar.setAdapter(seansAdapter);

        btnBiletKes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String secilenFilm = spinnerFilmler.getSelectedItem().toString();
                String secilenSeans = spinnerSeanslar.getSelectedItem().toString();
                String adetYazisi = txtBiletAdet.getText().toString();

                if (adetYazisi.isEmpty()) {
                    txtBiletAdet.setError("Kaç kişisiniz balım, yazmayı unuttun!");
                    kartBiletOzeti.setVisibility(View.GONE);
                    return;
                }

                int adet = Integer.parseInt(adetYazisi);
                int biletFiyati = 150;
                int toplamBiletTutari = adet * biletFiyati;
                int ekstraTutar = 0;
                String ekstralar = "";

                if (chkGozluk.isChecked()) {
                    ekstraTutar += (40 * adet);
                    ekstralar += "👓 3D Gözlük (" + adet + " Adet) ";
                }
                if (chkMisir.isChecked()) {
                    ekstraTutar += 90;
                    ekstralar += "🍿 Mısır ";
                }
                if (chkKola.isChecked()) {
                    ekstraTutar += 60;
                    ekstralar += "🥤 Kola ";
                }
                if (ekstralar.isEmpty()) {
                    ekstralar = "Ekstra Seçenek Yok 😔";
                }

                double genelToplam = toplamBiletTutari + ekstraTutar;
                String indirimDetay = "İndirim Yok ❌";
                if (switchOgrenci.isChecked()) {
                    double indirimMiktari = genelToplam * 0.20;
                    genelToplam = genelToplam - indirimMiktari;
                    indirimDetay = "🎓 BARÜ Öğrenci İndirimi (-" + (int)indirimMiktari + " TL)";
                }

                lblOzetFilm.setText("🎬 Film: " + secilenFilm);
                lblOzetSeans.setText("⏰ Seans Saat: " + secilenSeans);
                lblOzetEkstralar.setText("➕ Seçtiklerin: " + ekstralar);
                lblOzetIndirim.setText("🎁 Kampanya: " + indirimDetay);
                lblOzetTutar.setText("Toplam Ödeme: " + (int)genelToplam + " TL");

                kartBiletOzeti.setVisibility(View.VISIBLE);
            }
        });
    }
}