package com.example.project10;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class NotesAdapter extends RecyclerView.Adapter<NotesAdapter.ViewHolder> {

    ArrayList<NoteModel> list;
    OnNoteClick listener;
    Context context;

    public interface OnNoteClick {
        void onClick(int position);
    }

    public NotesAdapter(Context context, ArrayList<NoteModel> list, OnNoteClick listener) {
        this.context = context;
        this.list = list;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_note, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        NoteModel note = list.get(position);

        holder.title.setText(note.getTitle());
        holder.content.setText(note.getContent());
        holder.translation.setText(note.getTranslation());

        holder.itemView.setOnClickListener(v -> listener.onClick(position));

        holder.btnDelete.setOnClickListener(v -> {
            list.remove(position);
            notifyDataSetChanged();
            NotesStorage storage = new NotesStorage(context);
            storage.saveNotes(list);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView title, content, translation;
        ImageView btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.tvTitle);
            content = itemView.findViewById(R.id.tvContent);
            translation = itemView.findViewById(R.id.tvTranslation);
            btnDelete = itemView.findViewById(R.id.btnDelete);

        }
    }
}
