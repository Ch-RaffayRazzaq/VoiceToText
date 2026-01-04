package com.example.project10;

public class NoteModel {
    private String title, content, translation;

    public NoteModel(String title, String content) {
        this.title = title;
        this.content = content;
        this.translation = "";
    }

    public NoteModel(String title, String content, String translation) {
        this.title = title;
        this.content = content;
        this.translation = translation;
    }

    public String getTitle() { return title; }
    public String getContent() { return content; }
    public String getTranslation() { return translation; }

    public void setTitle(String title) { this.title = title; }
    public void setContent(String content) { this.content = content; }
    public void setTranslation(String translation) { this.translation = translation; }
}
