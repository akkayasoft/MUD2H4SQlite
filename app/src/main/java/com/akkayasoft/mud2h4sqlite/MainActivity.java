package com.akkayasoft.mud2h4sqlite;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    SQLiteDatabase database;
    ListView listView;
    ArrayList<Urun> urunListesi;
    UrunAdapter urunAdapter;
    Button btnYeniKayit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);
        btnYeniKayit = findViewById(R.id.btnYeniKayit);
        urunListesi = new ArrayList<>();

        database = this.openOrCreateDatabase("urunler", MODE_PRIVATE, null);
        
        // Tabloyu oluştur (eğer yoksa)
        String TABLO = "CREATE TABLE IF NOT EXISTS urunler(id INTEGER PRIMARY KEY, urunadi VARCHAR, fiyat DOUBLE, adet INTEGER)";
        database.execSQL(TABLO);

        urunAdapter = new UrunAdapter(this, urunListesi);
        listView.setAdapter(urunAdapter);

        btnYeniKayit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, YeniKayitActivity.class);
                startActivity(intent);
            }
        });

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Intent intent = new Intent(MainActivity.this, UrunDetayActivity.class);
                intent.putExtra("id", urunListesi.get(i).getId());
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        verileriGetir();
    }

    private void verileriGetir() {
        try {
            Cursor cursor = database.rawQuery("SELECT * FROM urunler", null);
            int idIndex = cursor.getColumnIndex("id");
            int urunadiIndex = cursor.getColumnIndex("urunadi");
            int fiyatIndex = cursor.getColumnIndex("fiyat");
            int adetIndex = cursor.getColumnIndex("adet");

            urunListesi.clear();

            while (cursor.moveToNext()) {
                int id = cursor.getInt(idIndex);
                String urunadi = cursor.getString(urunadiIndex);
                double fiyat = cursor.getDouble(fiyatIndex);
                int adet = cursor.getInt(adetIndex);

                Urun urun = new Urun(id, urunadi, fiyat, adet);
                urunListesi.add(urun);
            }

            urunAdapter.notifyDataSetChanged();
            cursor.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
