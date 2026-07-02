package com.example.finalexam;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.finalexam.databinding.ActivityAddEditBinding; // هذا هو البايندنق الصحيح لهذه الشاشة

public class AddEditActivity extends AppCompatActivity {

    public static ActivityAddEditBinding mainBinding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        mainBinding = ActivityAddEditBinding.inflate(getLayoutInflater());

        // نستخدم mainBinding.getRoot() بدلاً من binding.getRoot()
        setContentView(mainBinding.getRoot());

        Intent intent = getIntent();
        if (intent.hasExtra("word")) {
            mainBinding.editTextWordInput.setText(intent.getStringExtra("word"));
            mainBinding.editTextMeaningInput.setText(intent.getStringExtra("meaning"));
        }

        // زر الحفظ
        mainBinding.buttonSaveWord.setOnClickListener(v -> {
            String word = mainBinding.editTextWordInput.getText().toString();
            String meaning = mainBinding.editTextMeaningInput.getText().toString();

            if (word.isEmpty() || meaning.isEmpty()) {
                Toast.makeText(this, "Please enter both fields", Toast.LENGTH_SHORT).show();
            } else {
                Intent resultIntent = new Intent();
                resultIntent.putExtra("word", word);
                resultIntent.putExtra("meaning", meaning);
                setResult(RESULT_OK, resultIntent);
                finish();
            }
        });
    }
}