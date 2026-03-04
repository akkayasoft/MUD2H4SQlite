package com.akkayasoft.mud2h4sqlite;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class YeniKayitActivity extends AppCompatActivity {

    EditText etUrunAdi, etFiyat, etAdet;
    Button btnKaydet;
    SQLiteDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_yeni_kayit);

        etUrunAdi = findViewById(R.id.etUrunAdi);
        etFiyat = findViewById(R.id.etFiyat);
        etAdet = findViewById(R.id.etAdet);
        btnKaydet = findViewById(R.id.btnKaydet);

        database = this.openOrCreateDatabase("urunler", MODE_PRIVATE, null);

        btnKaydet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                kaydet();
            }
        });
    }

    private void kaydet() {
        String urunAdi = etUrunAdi.getText().toString();
        String fiyatStr = etFiyat.getText().toString();
        String adetStr = etAdet.getText().toString();

        if (urunAdi.isEmpty() || fiyatStr.isEmpty() || adetStr.isEmpty()) {
            Toast.makeText(this, "Lütfen tüm alanları doldurun", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double fiyat = Double.parseDouble(fiyatStr);
            int adet = Integer.parseInt(adetStr);

            String sql = "INSERT INTO urunler (urunadi, fiyat, adet) VALUES (?, ?, ?)";
            SQLiteStatement statement = database.compileStatement(sql);
            statement.bindString(1, urunAdi);
            statement.bindDouble(2, fiyat);
            statement.bindLong(3, adet);
            statement.executeInsert();

            Toast.makeText(this, "Kayıt Başarılı", Toast.LENGTH_SHORT).show();
            finish(); // Activity'yi kapat ve ana ekrana dön
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Hata oluştu!", Toast.LENGTH_SHORT).show();
        }
    }
}
