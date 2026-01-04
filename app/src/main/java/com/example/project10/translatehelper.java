// TranslateHelper.java
package com.example.project10;

import android.widget.TextView;
import androidx.annotation.NonNull;
import com.google.mlkit.nl.translate.Translator;
import com.google.mlkit.nl.translate.TranslatorOptions;
import com.google.mlkit.nl.translate.Translation;
import com.google.mlkit.nl.translate.TranslateLanguage;

public class translatehelper {

    /**
     * Translate text to target language and set to a TextView
     * @param inputText The text to translate
     * @param targetLangCode e.g., TranslateLanguage.HINDI, TranslateLanguage.FRENCH
     * @param tvTranslation TextView to show translated text
     */
    public static void translateText(@NonNull String inputText, @NonNull String targetLangCode, @NonNull TextView tvTranslation) {

        TranslatorOptions options = new TranslatorOptions.Builder()
                .setSourceLanguage(TranslateLanguage.ENGLISH)  // assuming input is English
                .setTargetLanguage(targetLangCode)
                .build();

        final Translator translator = Translation.getClient(options);

        // Download model if needed
        translator.downloadModelIfNeeded()
                .addOnSuccessListener(unused -> {
                    translator.translate(inputText)
                            .addOnSuccessListener(translatedText -> tvTranslation.setText(translatedText))
                            .addOnFailureListener(e -> tvTranslation.setText(inputText)); // fallback original
                })
                .addOnFailureListener(e -> tvTranslation.setText(inputText)); // fallback original
    }
}
