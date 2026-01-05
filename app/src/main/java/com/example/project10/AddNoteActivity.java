package com.example.project10;

import android.content.Intent;
import android.os.Bundle;
import android.speech.RecognizerIntent;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Locale;

import com.google.mlkit.nl.translate.TranslateLanguage;

public class AddNoteActivity extends AppCompatActivity {

    EditText etTitle, etContent;
    TextView tvTranslation;
    Button btnVoice, btnSave;

    boolean isEdit;
    int position;

    translatehelper translateHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);

        etTitle = findViewById(R.id.etTitle);
        etContent = findViewById(R.id.etContent);
        tvTranslation = findViewById(R.id.tvTranslation);
        btnVoice = findViewById(R.id.btnVoice);
        btnSave = findViewById(R.id.btnSave);

        // ✅ CORRECT OBJECT CREATION
        translateHelper = new translatehelper(this);

        isEdit = getIntent().getBooleanExtra("isEdit", false);
        position = getIntent().getIntExtra("position", -1);

        if (isEdit) {
            etTitle.setText(getIntent().getStringExtra("title"));
            etContent.setText(getIntent().getStringExtra("content"));
        }

        btnVoice.setOnClickListener(v -> startVoiceInput());
        btnSave.setOnClickListener(v -> saveNote());

        etContent.addTextChangedListener(new SimpleTextWatcher() {
            @Override
            public void onTextChanged(String text) {
                if (text.isEmpty()) {
                    tvTranslation.setText("");
                    return;
                }

                String lang = detectLanguageCode();

                translateHelper.translateText(
                        text,
                        TranslateLanguage.ENGLISH,
                        lang,
                        tvTranslation
                );
            }
        });
    }

    private void startVoiceInput() {
        Intent intent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
        intent.putExtra(
                RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
        );
        intent.putExtra(
                RecognizerIntent.EXTRA_LANGUAGE,
                Locale.getDefault()
        );
        startActivityForResult(intent, 50);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 50 && resultCode == RESULT_OK && data != null) {
            ArrayList<String> result =
                    data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);

            if (result != null && !result.isEmpty()) {
                etContent.append(result.get(0) + " ");
            }
        }
    }

    private void saveNote() {
        Intent i = new Intent();
        i.putExtra("title", etTitle.getText().toString());
        i.putExtra("content", etContent.getText().toString());
        i.putExtra("translation", tvTranslation.getText().toString());
        i.putExtra("isEdit", isEdit);
        i.putExtra("position", position);

        setResult(RESULT_OK, i);
        finish();
    }

    private String detectLanguageCode() {
        String locale = Locale.getDefault().getLanguage();

        switch (locale) {
            case "hi": return TranslateLanguage.HINDI;
            case "fr": return TranslateLanguage.FRENCH;
            case "ru": return TranslateLanguage.RUSSIAN;
            case "tr": return TranslateLanguage.TURKISH;
            default: return TranslateLanguage.URDU;
        }
    }
}
