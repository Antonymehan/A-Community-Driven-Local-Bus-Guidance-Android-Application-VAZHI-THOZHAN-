package com.vazhithozhan;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class BusTabsPagerAdapter extends FragmentStateAdapter {

    public BusTabsPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        if (position == 1) return new PrivateBusesFragment();
        return new GovtBusesFragment(); // default tab 0
    }

    @Override
    public int getItemCount() {
        return 2;
    }
}
