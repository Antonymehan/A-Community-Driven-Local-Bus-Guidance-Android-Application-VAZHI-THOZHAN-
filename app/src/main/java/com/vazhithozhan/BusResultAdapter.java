package com.vazhithozhan;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class BusResultAdapter extends RecyclerView.Adapter<BusResultAdapter.ViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(BusResult busResult);
    }

    private final List<BusResult> results;
    private OnItemClickListener listener;

    public BusResultAdapter(List<BusResult> results) {
        this.results = results;
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_bus_result, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        BusResult result = results.get(position);
        holder.tvDepartureTime.setText(result.getDepartureTime());
        holder.tvArrivalTime.setText(result.getArrivalTime());
        holder.tvDuration.setText(result.getDuration());
        holder.tvBusName.setText(result.getBusName());
        holder.tvDays.setText(result.getDays());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onItemClick(result);
        });
    }

    @Override
    public int getItemCount() {
        return results.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvDepartureTime, tvArrivalTime, tvDuration, tvBusName, tvDays;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDepartureTime = itemView.findViewById(R.id.tvDepartureTime);
            tvArrivalTime   = itemView.findViewById(R.id.tvArrivalTime);
            tvDuration      = itemView.findViewById(R.id.tvDuration);
            tvBusName       = itemView.findViewById(R.id.tvBusName);
            tvDays          = itemView.findViewById(R.id.tvDays);
        }
    }
}
