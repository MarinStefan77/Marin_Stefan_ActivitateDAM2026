package com.example.seminar4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.RatingBar;
import android.widget.TextView;

import java.util.List;

public class ListaMasiniAdapter extends BaseAdapter {

    private List<Masina> listaMasini;
    private Context ctx;
    private int layout;

    public ListaMasiniAdapter(List<Masina> listaMasini, Context ctx, int layout) {
        this.listaMasini = listaMasini;
        this.ctx = ctx;
        this.layout = layout;
    }

    @Override
    public int getCount() {
        return listaMasini.size();
    }

    @Override
    public Masina getItem(int position) {
        return listaMasini.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater = LayoutInflater.from(ctx);
        View v = inflater.inflate(layout, parent, false);

        TextView tvMarca = v.findViewById(R.id.tvItemMarca);
        TextView tvPret = v.findViewById(R.id.tvItemPret);
        TextView tvTip = v.findViewById(R.id.tvItemTip);
        TextView tvElectrica = v.findViewById(R.id.tvItemElectrica);
        RatingBar rbRating = v.findViewById(R.id.rbItemRating);

        Masina masina = getItem(position);

        tvMarca.setText(ctx.getString(R.string.item_marca_an, masina.getMarca(), masina.getAnFabricatie()));
        tvPret.setText(ctx.getString(R.string.item_pret, masina.getPret()));
        tvTip.setText(ctx.getString(R.string.item_tip, masina.getTipCaroserie(), masina.getTractiune()));
        tvElectrica.setText(masina.isEsteElectrica() ? R.string.item_electrica : R.string.item_nu_electrica);
        rbRating.setRating(masina.getRating());

        return v;
    }
}
