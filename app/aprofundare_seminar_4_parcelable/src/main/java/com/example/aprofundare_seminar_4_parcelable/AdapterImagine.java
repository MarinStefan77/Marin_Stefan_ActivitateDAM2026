package com.example.aprofundare_seminar_4_parcelable;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class AdapterImagine  extends BaseAdapter {

    private List<ImagineSmartphone> listaImagini=null;
    private Context ctx;
    private int resursaLayout;

    public AdapterImagine(List<ImagineSmartphone> listaImagini, Context ctx, int resursaLayout) {
        this.listaImagini = listaImagini;
        this.ctx = ctx;
        this.resursaLayout = resursaLayout;
    }


    @Override
    public int getCount() {
        return listaImagini.size();
    }

    @Override
    public Object getItem(int position) {
        return listaImagini.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        LayoutInflater inflater=LayoutInflater.from(ctx);
        View v=inflater.inflate(resursaLayout,parent,false);
        ImageView ivImagine=v.findViewById(R.id.ivImagineRand);
        TextView tvDescriere=v.findViewById(R.id.tvDescriereRand);

        ImagineSmartphone item= (ImagineSmartphone) getItem(position);

        tvDescriere.setText(item.getDescriere());
        if(item.getImagine()!=null)
        {
            ivImagine.setImageBitmap(item.getImagine());
        }

        return v;
    }
}
