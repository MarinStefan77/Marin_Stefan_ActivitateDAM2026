package com.example.seminar4;

import android.content.Intent;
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
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class ActivitateImagini extends AppCompatActivity {

    private List<ImagineMasina> lista = null;
    private MasinaAdapter adapter = null;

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

        ListView lvImagini = findViewById(R.id.lvImagini);

        List<String> linkuriImagini = new ArrayList<>();
        linkuriImagini.add("https://images.pexels.com/photos/36644271/pexels-photo-36644271/free-photo-of-renault-clio-ro-u-pe-autostrada-in-ankara-turcia.jpeg");
        linkuriImagini.add("https://www.4tuning.ro/images/2019-bmw-seria-3-galerie-foto/2019-bmw-seria-3-galerie-foto-2ef11f17a2518d2cd5-0-0-0-0-0.jpg");
        linkuriImagini.add("https://autovit.ro/blog/wp-content/uploads/2019/11/vanzare-masina_1473761828.jpg");
        linkuriImagini.add("https://sb.kaleidousercontent.com/67418/960x550/d2745edc21/cars-no-bg-1.png");
        linkuriImagini.add("https://www.4tuning.ro/images/cele-mai-puternice-mercedes-uri-pe-care-le-po/cele-mai-puternice-mercedes-uri-pe-care-le-po-fa425f7a3a0407119e-0-0-0-0-0.jpg");

        List<Bitmap> imagini = new ArrayList<>();

        Executor executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        executor.execute(() -> {
            for (String link : linkuriImagini) {
                HttpURLConnection con = null;
                try {
                    URL url = new URL(link);
                    con = (HttpURLConnection) url.openConnection();
                    InputStream is = con.getInputStream();
                    imagini.add(BitmapFactory.decodeStream(is));
                    is.close();
                } catch (Exception e) {
                    imagini.add(null);
                    e.printStackTrace();
                } finally {
                    if (con != null) {
                        con.disconnect();
                    }
                }
            }

            handler.post(() -> {
                lista = new ArrayList<>();
                lista.add(new ImagineMasina("Renault clio rosu", imagini.get(0), "https://www.cars-data.com/en/renault/clio"));
                lista.add(new ImagineMasina("bmw seria 3 alb", imagini.get(1), "https://www.press.bmwgroup.com/global/article/detail/T0285128EN/the-all-new-bmw-3-series-sedan"));
                lista.add(new ImagineMasina("audi alb", imagini.get(2), "https://www.automarket.ro/masini-noi/audi"));
                lista.add(new ImagineMasina("Suzuki gri", imagini.get(3), "https://www.autocentrum.pl/suzuki/"));
                lista.add(new ImagineMasina("Mercedes amg portocaliu", imagini.get(4), "https://www.mercedes-amg.com/en/gt-coupe-63-pro"));
                adapter = new MasinaAdapter(lista, getApplicationContext(), R.layout.item_masina);
                lvImagini.setAdapter(adapter);
            });
        });

        lvImagini.setOnItemClickListener((parent, view, position, id) -> {
            Intent it = new Intent(getApplicationContext(), ActivitateWebView.class);
            it.putExtra("link", lista.get(position).getLinkPagina());
            startActivity(it);
        });
    }
}