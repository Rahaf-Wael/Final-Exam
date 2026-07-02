package com.example.finalexam;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.finalexam.databinding.ActivityMainBinding;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    public static ActivityMainBinding mainBinding;
    private List<WordModel> wordList = new ArrayList<>();
    private WordAdapter adapter;
    private static final int ADD_REQUEST = 1;
    private static final int EDIT_REQUEST = 2;
    private int editPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (savedInstanceState != null) {
            wordList = (List<WordModel>) savedInstanceState.getSerializable("word_list");
        }

        mainBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mainBinding.getRoot());

        adapter = new WordAdapter(wordList, new WordAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                editPosition = position;
                Intent intent = new Intent(MainActivity.this, AddEditActivity.class);
                intent.putExtra("word", wordList.get(position).getWord());
                intent.putExtra("meaning", wordList.get(position).getMeaning());
                startActivityForResult(intent, EDIT_REQUEST);
            }

            @Override
            public void onItemLongClick(int position) {
                new AlertDialog.Builder(MainActivity.this)
                        .setTitle("Delete Word")
                        .setMessage("Are you sure you want to delete this word?")
                        .setPositiveButton("Yes", (dialog, which) -> {
                            wordList.remove(position);
                            adapter.notifyDataSetChanged();
                            updateEmptyState();
                            Toast.makeText(MainActivity.this, "Word Deleted", Toast.LENGTH_SHORT).show();
                        })
                        .setNegativeButton("No", null)
                        .show();
            }
        });

        mainBinding.recyclerViewWords.setLayoutManager(new LinearLayoutManager(this));
        mainBinding.recyclerViewWords.setAdapter(adapter);

        // تحديث الحالة عند فتح التطبيق
        updateEmptyState();

        mainBinding.buttonAddWord.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddEditActivity.class);
            startActivityForResult(intent, ADD_REQUEST);
        });
    }

    // تم التعديل هنا للتحكم في empty_state_container
    private void updateEmptyState() {
        if (wordList.isEmpty()) {
            mainBinding.emptyStateContainer.setVisibility(View.VISIBLE);
        } else {
            mainBinding.emptyStateContainer.setVisibility(View.GONE);
        }
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putSerializable("word_list", (ArrayList) wordList);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK && data != null) {
            String word = data.getStringExtra("word");
            String meaning = data.getStringExtra("meaning");

            if (requestCode == ADD_REQUEST) {
                wordList.add(new WordModel(word, meaning));
                Toast.makeText(this, "Word Added", Toast.LENGTH_SHORT).show();
            } else if (requestCode == EDIT_REQUEST && editPosition != -1) {
                wordList.get(editPosition).setWord(word);
                wordList.get(editPosition).setMeaning(meaning);
                Toast.makeText(this, "Word Updated", Toast.LENGTH_SHORT).show();
            }
            adapter.notifyDataSetChanged();
            updateEmptyState(); // تحديث الحالة بعد أي تغيير
        }
    }
}