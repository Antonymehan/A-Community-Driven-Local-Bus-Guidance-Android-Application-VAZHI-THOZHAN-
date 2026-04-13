package com.vazhithozhan;

import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {

    // Drawer state
    private boolean isDrawerOpen = false;

    // Views
    private FrameLayout drawerOverlay;
    private View drawerPanel;
    private View drawerScrim;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        setupViewPagerAndTabs();
        setupDrawer();
        setupFab();
    }

    // ── ViewPager + TabLayout ────────────────────────────────────────────────

    private void setupViewPagerAndTabs() {
        TabLayout tabLayout     = findViewById(R.id.tabLayout);
        ViewPager2 viewPager    = findViewById(R.id.viewPager);
        View btnMenu            = findViewById(R.id.btnMenu);

        BusTabsPagerAdapter adapter = new BusTabsPagerAdapter(this);
        viewPager.setAdapter(adapter);

        // Disable over-scroll on ViewPager so swipe feels snappy
        viewPager.setOffscreenPageLimit(1);

        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            if (position == 0) tab.setText(getString(R.string.government_buses));
            else               tab.setText(getString(R.string.private_buses));
        }).attach();

        btnMenu.setOnClickListener(v -> toggleDrawer());
    }

    // ── Side Drawer ──────────────────────────────────────────────────────────

    private void setupDrawer() {
        drawerOverlay = findViewById(R.id.drawerOverlay);
        drawerPanel   = findViewById(R.id.drawerPanel);
        drawerScrim   = findViewById(R.id.drawerScrim);

        // Close on scrim tap
        drawerScrim.setOnClickListener(v -> closeDrawer());

        // Menu items
        TextView menuRefresh  = findViewById(R.id.menuRefreshRoutes);
        TextView menuSaved    = findViewById(R.id.menuSavedTimings);
        TextView menuTips     = findViewById(R.id.menuTravelTips);
        TextView menuAbout    = findViewById(R.id.menuAboutUs);

        menuRefresh.setOnClickListener(v -> {
            closeDrawer();
            Toast.makeText(this, "Routes refreshed", Toast.LENGTH_SHORT).show();
        });

        menuSaved.setOnClickListener(v -> {
            closeDrawer();
            startActivity(new Intent(this, SavedTimingsActivity.class));
        });

        menuTips.setOnClickListener(v -> {
            closeDrawer();
            Toast.makeText(this, "Travel Tips coming soon", Toast.LENGTH_SHORT).show();
        });

        menuAbout.setOnClickListener(v -> {
            closeDrawer();
            Toast.makeText(this, "Vazhi Thozhan – Local Bus Guide", Toast.LENGTH_LONG).show();
        });
    }

    private void toggleDrawer() {
        if (isDrawerOpen) closeDrawer();
        else openDrawer();
    }

    private void openDrawer() {
        isDrawerOpen = true;
        drawerOverlay.setVisibility(View.VISIBLE);

        // Slide in panel from left
        drawerPanel.setTranslationX(-drawerPanel.getWidth() == 0
                ? -900 : -drawerPanel.getWidth());
        drawerPanel.animate()
                .translationX(0)
                .setDuration(280)
                .setInterpolator(new DecelerateInterpolator())
                .start();

        // Fade in scrim
        drawerScrim.setAlpha(0f);
        ObjectAnimator.ofFloat(drawerScrim, "alpha", 0f, 1f)
                .setDuration(280).start();
    }

    private void closeDrawer() {
        isDrawerOpen = false;
        drawerPanel.animate()
                .translationX(-drawerPanel.getWidth())
                .setDuration(240)
                .setInterpolator(new DecelerateInterpolator())
                .withEndAction(() -> drawerOverlay.setVisibility(View.GONE))
                .start();

        ObjectAnimator.ofFloat(drawerScrim, "alpha", 1f, 0f)
                .setDuration(240).start();
    }

    // ── FAB ─────────────────────────────────────────────────────────────────

    private void setupFab() {
        FloatingActionButton fab = findViewById(R.id.fabChat);
        fab.setOnClickListener(v ->
                startActivity(new Intent(this, ChatActivity.class)));
    }

    // ── Back press ───────────────────────────────────────────────────────────

    @Override
    public void onBackPressed() {
        if (isDrawerOpen) {
            closeDrawer();
        } else {
            super.onBackPressed();
        }
    }
}
