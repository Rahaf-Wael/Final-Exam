package com.example.finalexam;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class WordAdapter extends RecyclerView.Adapter<WordAdapter.WordViewHolder> {

    private List<WordModel> wordList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(int position);

        void onItemLongClick(int position);
    }

    public WordAdapter(List<WordModel> wordList, OnItemClickListener listener) {
        this.wordList = wordList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public WordViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_word, parent, false);
        return new WordViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull WordViewHolder holder, int position) {
        WordModel currentItem = wordList.get(position);
        holder.text_view_word.setText(currentItem.getWord());
        holder.text_view_meaning.setText(currentItem.getMeaning());
    }

    @Override
    public int getItemCount() { return wordList.size(); }

    public class WordViewHolder extends RecyclerView.ViewHolder {
        TextView text_view_word, text_view_meaning;

        public WordViewHolder(View itemView) {
            super(itemView);
            text_view_word = itemView.findViewById(R.id.text_view_word);
            text_view_meaning = itemView.findViewById(R.id.text_view_meaning);

            itemView.setOnClickListener(v -> listener.onItemClick(getAdapterPosition()));
            itemView.setOnLongClickListener(v -> {
                listener.onItemLongClick(getAdapterPosition());
                return true;
            });
        }
    }
}