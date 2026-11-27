package com.example.seminar9;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class ActivitateVreme extends AppCompatActivity {
    private EditText etOras;
    private Spinner spZile;
    private Button btnCauta;
    private TextView tvRezultat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_activitate_vreme);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etOras = findViewById(R.id.etOras);
        spZile = findViewById(R.id.spZile);
        btnCauta = findViewById(R.id.btnCauta);
        tvRezultat = findViewById(R.id.tvRezultat);

        spZile.setAdapter(new ArrayAdapter<String>(this,
                android.R.layout.simple_spinner_dropdown_item,
                new String[]{"1 zi", "5 zile"}));

        Executor executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        btnCauta.setOnClickListener(v -> {
            String orasAles = etOras.getText().toString();
            String metoda = spZile.getSelectedItemPosition() == 0 ? "1day" : "5day";

            executor.execute(new Runnable() {
                @Override
                public void run() {
                    String link = "https://dataservice.accuweather.com/locations/v1/cities/search?q="
                            + orasAles + "&apikey=cheieapi";
                    try {
                        URL url = new URL(link);
                        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                        StringBuilder builder = new StringBuilder("");
                        String linie;
                        while ((linie = reader.readLine()) != null) {
                            builder.append(linie);
                        }
                        reader.close();
                        conn.disconnect();

                        JSONArray vector = new JSONArray(builder.toString());
                        JSONObject obiect = vector.getJSONObject(0);
                        String cheieOras = obiect.getString("Key");
                        Log.d("VREME", "Cheie oras: " + cheieOras);

                        String keyLink = "https://dataservice.accuweather.com/forecasts/v1/daily/" + metoda + "/"
                                + cheieOras + "?apikey=cheieapi";

                        URL urlNou = new URL(keyLink);
                        HttpURLConnection connNou = (HttpURLConnection) urlNou.openConnection();
                        BufferedReader readerNou = new BufferedReader(new InputStreamReader(connNou.getInputStream()));
                        StringBuilder builderNou = new StringBuilder("");
                        while ((linie = readerNou.readLine()) != null) {
                            builderNou.append(linie);
                        }
                        readerNou.close();
                        connNou.disconnect();

                        JSONObject obj = new JSONObject(builderNou.toString());
                        JSONArray zile = obj.getJSONArray("DailyForecasts");

                        StringBuilder rezultat = new StringBuilder("");
                        for (int i = 0; i < zile.length(); i++) {
                            JSONObject temperatura = zile.getJSONObject(i).getJSONObject("Temperature");
                            double min = temperatura.getJSONObject("Minimum").getDouble("Value");
                            double max = temperatura.getJSONObject("Maximum").getDouble("Value");
                            rezultat.append("Ziua ").append(i + 1)
                                    .append(": Min ").append(min)
                                    .append(" / Max ").append(max).append("\n");
                        }

                        handler.post(() -> tvRezultat.setText(rezultat.toString()));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        });
    }
}