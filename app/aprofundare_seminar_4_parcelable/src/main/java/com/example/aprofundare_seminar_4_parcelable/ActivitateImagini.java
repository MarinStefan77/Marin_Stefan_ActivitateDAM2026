package com.example.aprofundare_seminar_4_parcelable;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ActivitateImagini extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_activitate_imagini);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        List<ImagineSmartphone> listaImagini = new ArrayList<>();
        listaImagini.add(new ImagineSmartphone("iphone 15-verde", "https://images1.mobilissimo.ro/zId/65014a6d100e9.jpg"));
        listaImagini.add(new ImagineSmartphone("s26 albastru", "https://lcdn.altex.ro/media/catalog/product/s/2/s26_violet_11_62c357e9.jpg"));
        listaImagini.add(new ImagineSmartphone("one plus 12 negru", "https://image01.oneplus.net/media/202405/28/b96848b7acd10dafde32203d12f6fea7.png"));
        listaImagini.add(new ImagineSmartphone("google pixel 9 roz", "https://cdn.kalvo.com/uploads/img/gallery/63967-google-pixel-9-1.jpg"));
        listaImagini.add(new ImagineSmartphone("xiaomi 14 gri", "https://p1.akcdn.net/full/1256666383.xiaomi-14-5g-512gb-12gb-ram-dual.jpg"));

        ListView lvImagini = findViewById(R.id.lvImagini);
        AdapterImagine adapter = new AdapterImagine(
                listaImagini,
                getApplicationContext(),
                R.layout.item_imagine
        );
        lvImagini.setAdapter(adapter);

        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        executor.execute(() -> {
            for (ImagineSmartphone item : listaImagini) {
                try {
                    URL url = new URL(item.getUrlImagine());
                    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                    conn.setRequestProperty("User-Agent", "Mozilla/5.0");
                    InputStream inputStream = conn.getInputStream();

                    Bitmap bitmap = BitmapFactory.decodeStream(inputStream);
                    item.setImagine(bitmap);

                    inputStream.close();
                    conn.disconnect();

                    handler.post(() -> adapter.notifyDataSetChanged());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
}