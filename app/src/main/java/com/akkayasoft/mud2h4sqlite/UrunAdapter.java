package com.akkayasoft.mud2h4sqlite;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Locale;

public class UrunAdapter extends BaseAdapter {

    Context context;
    ArrayList<Urun> liste;

    public UrunAdapter(Context context, ArrayList<Urun> liste) {
        this.context = context;
        this.liste = liste;
    }

    @Override
    public int getCount() {
        return liste.size();
    }

    @Override
    public Object getItem(int i) {
        return liste.get(i);
    }

    @Override
    public long getItemId(int i) {
        return liste.get(i).getId();
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = LayoutInflater.from(context).inflate(R.layout.listview_satir, viewGroup, false);
        }

        ImageView imgUrun = view.findViewById(R.id.imgUrun);
        TextView txtUrunAdi = view.findViewById(R.id.txtUrunAdi);
        TextView txtFiyat = view.findViewById(R.id.txtFiyat);
        TextView txtAdet = view.findViewById(R.id.txtAdet);

        Urun urun = liste.get(i);

        txtUrunAdi.setText(urun.getUrunadi());
        txtFiyat.setText(String.format(Locale.getDefault(), "%.2f TL", urun.getFiyat()));
        txtAdet.setText(String.valueOf(urun.getAdet()));

        // Ürün adına göre resim bulma (örn: "Televizyon" -> res/drawable/televizyon.png)
        String imageName = urun.getUrunadi().toLowerCase(Locale.ENGLISH)
                .replace("ı", "i")
                .replace("ğ", "g")
                .replace("ü", "u")
                .replace("ş", "s")
                .replace("ö", "o")
                .replace("ç", "c")
                .replaceAll("\\s+", "_");

        int resId = context.getResources().getIdentifier(imageName, "drawable", context.getPackageName());

        if (resId != 0) {
            imgUrun.setImageResource(resId);
        } else if (urun.getResim() != null) {
            imgUrun.setImageBitmap(urun.getResim());
        } else {
            imgUrun.setImageResource(R.mipmap.ic_launcher); // Varsayılan resim
        }

        return view;
    }
}
