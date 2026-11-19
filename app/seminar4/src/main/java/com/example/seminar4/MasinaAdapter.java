package com.example.seminar4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;

import java.util.List;

public class MasinaAdapter extends BaseAdapter {

    private List<ImagineMasina> listaImagini;
    private final Context ctx;
    private final int layout;


    public MasinaAdapter(List<ImagineMasina> listaImagini, Context ctx, int layout) {
        this.listaImagini = listaImagini;
        this.ctx = ctx;
        this.layout = layout;
    }

    @Override
    public int getCount() {
        return listaImagini.size();
    }

    @Override
    public ImagineMasina getItem(int position) {
        return listaImagini.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater=LayoutInflater.from(ctx);
        View v=inflater.inflate(layout,parent,false);
        ImageView ivImagine=v.findViewById(R.id.ivImagineRand);
        TextView tvDescriere=v.findViewById(R.id.tvDescriereRand);

        ImagineMasina item=  getItem(position);

        tvDescriere.setText(item.getDescriereImagine());
        if(item.getImagine()!=null)
        {
            ivImagine.setImageBitmap(item.getImagine());
        }

        return v;
    }
}