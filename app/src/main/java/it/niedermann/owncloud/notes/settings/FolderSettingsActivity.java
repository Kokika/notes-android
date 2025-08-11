/*
 * Nextcloud Notes - Android Client
 *
 * SPDX-FileCopyrightText: 2024 Nextcloud GmbH and Nextcloud contributors
 * SPDX-License-Identifier: GPL-3.0-or-later
 */

package it.niedermann.owncloud.notes.settings;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import android.content.SharedPreferences;
import android.text.InputType;
import android.widget.EditText;

import androidx.appcompat.app.AlertDialog;

import it.niedermann.owncloud.notes.R;
import it.niedermann.owncloud.notes.main.navigation.NavigationItem;
import it.niedermann.owncloud.notes.persistence.NotesRepository;
import it.niedermann.owncloud.notes.persistence.entity.CategoryWithNotesCount;

public class FolderSettingsActivity extends AppCompatActivity implements FolderSettingsAdapter.OnItemClickListener {

    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_folder_settings);

        sharedPreferences = getSharedPreferences("folder_settings", MODE_PRIVATE);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        RecyclerView recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        NotesRepository notesRepository = NotesRepository.getInstance(getApplication());
        notesRepository.getCategoriesWithNotesCount(true).observe(this, categories -> {
            List<String> folderNames = new ArrayList<>();
            for (CategoryWithNotesCount category : categories) {
                folderNames.add(category.getCategory());
            }
            FolderSettingsAdapter adapter = new FolderSettingsAdapter(folderNames, this);
            recyclerView.setAdapter(adapter);
        });
    }

    @Override
    public void onItemClick(String folderName) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(folderName);

        final EditText input = new EditText(this);
        input.setInputType(InputType.TYPE_CLASS_TEXT);
        input.setText(sharedPreferences.getString(folderName, ""));
        builder.setView(input);

        builder.setPositiveButton(android.R.string.ok, (dialog, which) -> {
            String defaultNoteName = input.getText().toString();
            sharedPreferences.edit().putString(folderName, defaultNoteName).apply();
        });
        builder.setNegativeButton(android.R.string.cancel, (dialog, which) -> dialog.cancel());

        builder.show();
    }
}
