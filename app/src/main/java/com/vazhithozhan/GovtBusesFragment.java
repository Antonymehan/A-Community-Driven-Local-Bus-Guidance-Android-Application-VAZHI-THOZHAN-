package com.vazhithozhan;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class GovtBusesFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_govt_buses, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        EditText etFrom       = view.findViewById(R.id.etFrom);
        EditText etTo         = view.findViewById(R.id.etTo);
        ImageButton btnSwap   = view.findViewById(R.id.btnSwap);
        Button btnFindBuses   = view.findViewById(R.id.btnFindBuses);

        // Swap from/to stops
        btnSwap.setOnClickListener(v -> {
            String temp = etFrom.getText().toString();
            etFrom.setText(etTo.getText().toString());
            etTo.setText(temp);
        });

        // Find buses
        btnFindBuses.setOnClickListener(v -> {
            String from = etFrom.getText().toString().trim();
            String to   = etTo.getText().toString().trim();

            if (TextUtils.isEmpty(from)) {
                etFrom.setError("Enter departure stop");
                etFrom.requestFocus();
                return;
            }
            if (TextUtils.isEmpty(to)) {
                etTo.setError("Enter destination stop");
                etTo.requestFocus();
                return;
            }

            Intent intent = new Intent(requireContext(), SearchResultsActivity.class);
            intent.putExtra(SearchResultsActivity.EXTRA_FROM,     from);
            intent.putExtra(SearchResultsActivity.EXTRA_TO,       to);
            intent.putExtra(SearchResultsActivity.EXTRA_BUS_TYPE, "GOVERNMENT");
            startActivity(intent);
        });
    }
}
