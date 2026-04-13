package com.vazhithozhan;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.chip.Chip;
import java.util.List;

public class SearchResultsActivity extends AppCompatActivity {

    public static final String EXTRA_FROM     = "extra_from";
    public static final String EXTRA_TO       = "extra_to";
    public static final String EXTRA_BUS_TYPE = "extra_bus_type";

    private String fromStop;
    private String toStop;
    private String busType;

    private BusResultAdapter adapter;
    private List<BusResult>  currentResults;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_results);

        // Read intent extras
        fromStop = getIntent().getStringExtra(EXTRA_FROM);
        toStop   = getIntent().getStringExtra(EXTRA_TO);
        busType  = getIntent().getStringExtra(EXTRA_BUS_TYPE);

        setupToolbar();
        setupRouteBar();
        setupChips();
        loadResults();
    }

    private void setupToolbar() {
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        findViewById(R.id.btnShare).setOnClickListener(v -> {
            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType("text/plain");
            share.putExtra(Intent.EXTRA_TEXT,
                    "Bus timings from " + fromStop + " to " + toStop);
            startActivity(Intent.createChooser(share, "Share via"));
        });

        findViewById(R.id.btnMore).setOnClickListener(v ->
                Toast.makeText(this, "More options", Toast.LENGTH_SHORT).show());
    }

    private void setupRouteBar() {
        ((TextView) findViewById(R.id.tvFromStop)).setText(fromStop);
        ((TextView) findViewById(R.id.tvToStop)).setText(toStop);
    }

    private void setupChips() {
        Chip chipAllDates = findViewById(R.id.chipAllDates);
        Chip chipRefresh  = findViewById(R.id.chipRefresh);

        chipRefresh.setOnClickListener(v -> {
            loadResults();
            Toast.makeText(this, "Results refreshed", Toast.LENGTH_SHORT).show();
        });

        chipAllDates.setOnClickListener(v ->
                Toast.makeText(this, "Date filter coming soon", Toast.LENGTH_SHORT).show());
    }

    private void loadResults() {
        RecyclerView rv = findViewById(R.id.rvResults);
        rv.setLayoutManager(new LinearLayoutManager(this));

        currentResults = DataRepository.getInstance().searchBuses(fromStop, toStop, busType);
        adapter = new BusResultAdapter(currentResults);
        adapter.setOnItemClickListener(result ->
                Toast.makeText(this,
                        result.getBusName() + " – " + result.getDepartureTime(),
                        Toast.LENGTH_SHORT).show());
        rv.setAdapter(adapter);
    }
}
