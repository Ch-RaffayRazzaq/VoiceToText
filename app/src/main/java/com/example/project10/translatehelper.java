package com.example.project10;

import android.content.Context;
import android.widget.TextView;

import com.google.mlkit.common.model.DownloadConditions;
import com.google.mlkit.nl.translate.Translation;
import com.google.mlkit.nl.translate.Translator;
import com.google.mlkit.nl.translate.TranslatorOptions;

public class translatehelper {

    Context context;

    public translatehelper(Context context) {
        this.context = context;
    }

    public void translateText(
            String text,
            String sourceLang,
            String targetLang,
            TextView output
    ) {

        TranslatorOptions options =
                new TranslatorOptions.Builder()
                        .setSourceLanguage(sourceLang)
                        .setTargetLanguage(targetLang)
                        .build();

        Translator translator = Translation.getClient(options);

        DownloadConditions conditions =
                new DownloadConditions.Builder().build();

        translator.downloadModelIfNeeded(conditions)
                .addOnSuccessListener(unused ->
                        translator.translate(text)
                                .addOnSuccessListener(output::setText)
                                .addOnFailureListener(e ->
                                        output.setText("Translation failed"))
                )
                .addOnFailureListener(e ->
                        output.setText("Model download failed"));
    }
}
