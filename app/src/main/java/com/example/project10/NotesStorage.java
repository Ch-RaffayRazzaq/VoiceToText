package com.example.project10;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;

public class NotesStorage {
    private static final String PREFS_NAME = "notes_pref";
    private static final String NOTES_KEY = "notes";
    private SharedPreferences sharedPreferences;
    private Gson gson;

    public NotesStorage(Context context) {
        sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        gson = new Gson();
    }

    public void saveNotes(ArrayList<NoteModel> notes) {
        String json = gson.toJson(notes);
        sharedPreferences.edit().putString(NOTES_KEY, json).apply();
    }

    public ArrayList<NoteModel> getNotes() {
        String json = sharedPreferences.getString(NOTES_KEY, null);
        if (json == null) return new ArrayList<>();
        Type type = new TypeToken<ArrayList<NoteModel>>() {}.getType();
        return gson.fromJson(json, type);
    }
}
