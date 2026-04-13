package com.vazhithozhan;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class SavedRouteAdapter extends RecyclerView.Adapter<SavedRouteAdapter.ViewHolder> {

    public interface OnRouteClickListener {
        void onRouteClick(SavedRoute route);
    }

    private final List<SavedRoute> routes;
    private OnRouteClickListener listener;

    public SavedRouteAdapter(List<SavedRoute> routes) {
        this.routes = routes;
    }

    public void setOnRouteClickListener(OnRouteClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_saved_route, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        SavedRoute route = routes.get(position);
        holder.tvFromStop.setText(route.getFromStop());
        holder.tvToStop.setText(route.getToStop());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onRouteClick(route);
        });
    }

    @Override
    public int getItemCount() {
        return routes.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvFromStop, tvToStop;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvFromStop = itemView.findViewById(R.id.tvFromStop);
            tvToStop   = itemView.findViewById(R.id.tvToStop);
        }
    }
}
