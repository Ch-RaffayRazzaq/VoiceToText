package com.example.project10;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    Toolbar toolbar;
    RecyclerView rvNotes;
    FloatingActionButton fabAdd;
    ArrayList<NoteModel> notesList;
    NotesAdapter adapter;
    NotesStorage storage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        storage = new NotesStorage(this);
        notesList = storage.getNotes();

        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        rvNotes = findViewById(R.id.rvNotes);
        fabAdd = findViewById(R.id.fabAddNote);

        rvNotes.setLayoutManager(new LinearLayoutManager(this));

        adapter = new NotesAdapter(this, notesList, position -> {
            Intent i = new Intent(MainActivity.this, AddNoteActivity.class);
            i.putExtra("isEdit", true);
            i.putExtra("title", notesList.get(position).getTitle());
            i.putExtra("content", notesList.get(position).getContent());
            i.putExtra("position", position);
            startActivityForResult(i, 200);
        });
        rvNotes.setAdapter(adapter);

        fabAdd.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, AddNoteActivity.class);
            startActivityForResult(i, 200);
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 200 && resultCode == RESULT_OK && data != null) {
            boolean isEdit = data.getBooleanExtra("isEdit", false);
            String title = data.getStringExtra("title");
            String content = data.getStringExtra("content");
            String translation = data.getStringExtra("translation");
            int pos = data.getIntExtra("position", -1);

            if (isEdit && pos != -1) {
                notesList.set(pos, new NoteModel(title, content, translation));
            } else {
                notesList.add(new NoteModel(title, content, translation));
            }
            adapter.notifyDataSetChanged();
            storage.saveNotes(notesList);
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_logout) {
            SharedPreferences prefs = getSharedPreferences("login_pref", MODE_PRIVATE);
            prefs.edit().putBoolean("isLoggedIn", false).apply();

            Intent i = new Intent(MainActivity.this, LoginActivity.class);
            i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(i);
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
