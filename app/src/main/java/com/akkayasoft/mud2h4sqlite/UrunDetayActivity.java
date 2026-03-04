package com.akkayasoft.mud2h4sqlite;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class UrunDetayActivity extends AppCompatActivity {

    ImageView imgDetayResim;
    EditText etDetayUrunAdi, etDetayFiyat, etDetayAdet;
    Button btnResimEkle, btnDegistir, btnSil, btnGeri;
    SQLiteDatabase database;
    int urunId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_urun_detay);

        imgDetayResim = findViewById(R.id.imgDetayResim);
        etDetayUrunAdi = findViewById(R.id.etDetayUrunAdi);
        etDetayFiyat = findViewById(R.id.etDetayFiyat);
        etDetayAdet = findViewById(R.id.etDetayAdet);
        btnResimEkle = findViewById(R.id.btnResimEkle);
        btnDegistir = findViewById(R.id.btnDegistir);
        btnSil = findViewById(R.id.btnSil);
        btnGeri = findViewById(R.id.btnGeri);

        database = this.openOrCreateDatabase("urunler", MODE_PRIVATE, null);

        Intent intent = getIntent();
        urunId = intent.getIntExtra("id", -1);

        if (urunId != -1) {
            veriyiGetir();
        }

        btnDegistir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                guncelle();
            }
        });

        btnSil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sil();
            }
        });

        btnGeri.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        btnResimEkle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(UrunDetayActivity.this, "Resim ekleme özelliği yakında!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void veriyiGetir() {
        Cursor cursor = database.rawQuery("SELECT * FROM urunler WHERE id = ?", new String[]{String.valueOf(urunId)});
        int urunadiIndex = cursor.getColumnIndex("urunadi");
        int fiyatIndex = cursor.getColumnIndex("fiyat");
        int adetIndex = cursor.getColumnIndex("adet");

        if (cursor.moveToFirst()) {
            String urunadi = cursor.getString(urunadiIndex);
            double fiyat = cursor.getDouble(fiyatIndex);
            int adet = cursor.getInt(adetIndex);

            etDetayUrunAdi.setText(urunadi);
            etDetayFiyat.setText(String.valueOf(fiyat));
            etDetayAdet.setText(String.valueOf(adet));

            // Resim gösterme mantığı (UrunAdapter ile aynı)
            String imageName = urunadi.toLowerCase(Locale.ENGLISH)
                    .replace("ı", "i")
                    .replace("ğ", "g")
                    .replace("ü", "u")
                    .replace("ş", "s")
                    .replace("ö", "o")
                    .replace("ç", "c")
                    .replaceAll("\\s+", "_");

            int resId = getResources().getIdentifier(imageName, "drawable", getPackageName());
            if (resId != 0) {
                imgDetayResim.setImageResource(resId);
            } else {
                imgDetayResim.setImageResource(R.mipmap.ic_launcher);
            }
        }
        cursor.close();
    }

    private void guncelle() {
        String urunAdi = etDetayUrunAdi.getText().toString();
        String fiyatStr = etDetayFiyat.getText().toString();
        String adetStr = etDetayAdet.getText().toString();

        if (urunAdi.isEmpty() || fiyatStr.isEmpty() || adetStr.isEmpty()) {
            Toast.makeText(this, "Alanlar boş bırakılamaz", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double fiyat = Double.parseDouble(fiyatStr);
            int adet = Integer.parseInt(adetStr);

            String sql = "UPDATE urunler SET urunadi = ?, fiyat = ?, adet = ? WHERE id = ?";
            SQLiteStatement statement = database.compileStatement(sql);
            statement.bindString(1, urunAdi);
            statement.bindDouble(2, fiyat);
            statement.bindLong(3, adet);
            statement.bindLong(4, urunId);
            statement.execute();

            Toast.makeText(this, "Güncellendi", Toast.LENGTH_SHORT).show();
            finish();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void sil() {
        try {
            String sql = "DELETE FROM urunler WHERE id = ?";
            SQLiteStatement statement = database.compileStatement(sql);
            statement.bindLong(1, urunId);
            statement.execute();

            Toast.makeText(this, "Silindi", Toast.LENGTH_SHORT).show();
            finish();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
