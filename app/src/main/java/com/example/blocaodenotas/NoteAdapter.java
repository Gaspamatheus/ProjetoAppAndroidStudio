package com.example.blocaodenotas;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;


import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;


import java.text.DateFormat;
import java.util.Date;


public class NoteAdapter extends ListAdapter<Note, NoteAdapter.VH> {


    interface OnNoteClick { void onClick(Note note); }
    private final OnNoteClick onNoteClick;


    protected NoteAdapter(OnNoteClick onNoteClick) {
        super(DIFF);
        this.onNoteClick = onNoteClick;
    }


    private static final DiffUtil.ItemCallback<Note> DIFF = new DiffUtil.ItemCallback<Note>() {
        @Override
        public boolean areItemsTheSame(@NonNull Note oldItem, @NonNull Note newItem) {
            return oldItem.id == newItem.id;
        }


        @Override
        public boolean areContentsTheSame(@NonNull Note oldItem, @NonNull Note newItem) {
            return oldItem.title.equals(newItem.title)
                    && oldItem.content.equals(newItem.content)
                    && oldItem.updatedAt == newItem.updatedAt;
        }
    };


    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_note, parent, false);
        return new VH(v);
    }


    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        Note n = getItem(position);
        h.tvTitle.setText(n.title.isEmpty() ? "(Sem título)" : n.title);
        h.tvContent.setText(n.content);
        String date = DateFormat.getDateTimeInstance().format(new Date(n.updatedAt));
        h.tvUpdatedAt.setText("Atualizado: " + date);
        h.itemView.setOnClickListener(v -> onNoteClick.onClick(n));
    }


    static class VH extends RecyclerView.ViewHolder {
        TextView tvTitle, tvContent, tvUpdatedAt;
        VH(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvContent = itemView.findViewById(R.id.tvContent);
            tvUpdatedAt = itemView.findViewById(R.id.tvUpdatedAt);
        }
    }
}