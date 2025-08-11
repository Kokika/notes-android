/*
 * Nextcloud Notes - Android Client
 *
 * SPDX-FileCopyrightText: 2024 Nextcloud GmbH and Nextcloud contributors
 * SPDX-License-Identifier: GPL-3.0-or-later
 */

package it.niedermann.owncloud.notes.settings;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import it.niedermann.owncloud.notes.R;
import it.niedermann.owncloud.notes.main.navigation.NavigationItem;

public class FolderSettingsAdapter extends RecyclerView.Adapter<FolderSettingsAdapter.ViewHolder> {

    private List<String> folderNames;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(String folderName);
    }

    public FolderSettingsAdapter(List<String> folderNames, OnItemClickListener listener) {
        this.folderNames = folderNames;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(android.R.layout.simple_list_item_1, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        String folderName = folderNames.get(position);
        holder.textView.setText(folderName);
        holder.itemView.setOnClickListener(v -> listener.onItemClick(folderName));
    }

    @Override
    public int getItemCount() {
        return folderNames.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public TextView textView;

        public ViewHolder(View view) {
            super(view);
            textView = view.findViewById(android.R.id.text1);
        }
    }
}
