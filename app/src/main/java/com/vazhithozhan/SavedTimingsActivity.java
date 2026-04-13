package com.vazhithozhan;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class SavedTimingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_saved_timings);

        ImageButton btnShare = findViewById(R.id.btnShare);
        btnShare.setOnClickListener(v -> {
            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType("text/plain");
            share.putExtra(Intent.EXTRA_TEXT, "My saved bus timings from Vazhi Thozhan");
            startActivity(Intent.createChooser(share, "Share via"));
        });

        setupList();
    }

    private void setupList() {
        RecyclerView rv = findViewById(R.id.rvSavedRoutes);
        rv.setLayoutManager(new LinearLayoutManager(this));

        List<SavedRoute> routes = DataRepository.getInstance().getSavedRoutes();
        SavedRouteAdapter adapter = new SavedRouteAdapter(routes);

        adapter.setOnRouteClickListener(route -> {
            // Navigate to search results for this saved route
            Intent intent = new Intent(this, SearchResultsActivity.class);
            intent.putExtra(SearchResultsActivity.EXTRA_FROM,     route.getFromStop());
            intent.putExtra(SearchResultsActivity.EXTRA_TO,       route.getToStop());
            intent.putExtra(SearchResultsActivity.EXTRA_BUS_TYPE, route.getBusType());
            startActivity(intent);
        });

        rv.setAdapter(adapter);
    }
}
