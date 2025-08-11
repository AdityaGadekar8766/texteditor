package com.example.assignment3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioGroup;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    private EditText editext;
    private RadioGroup radiogrp;
    private Button btnOkay;

    private ImageView bike1;
    private ImageView bike2;
    private ImageView bike3;
    private ImageView bike4;
    private ImageView bike5;
    private ImageView bike6;
    private ImageView bike7;
    private ImageView bike8;
    private ImageView bike9;


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.home_activity);

        editext = findViewById(R.id.editText);
        radiogrp = findViewById(R.id.rdiogrp);
        btnOkay = findViewById(R.id.btnOkay);
        bike1 = findViewById(R.id.bike1);
        bike2 = findViewById(R.id.bike2);
        bike3 = findViewById(R.id.bike3);
        bike4 = findViewById(R.id.bike4);
        bike5 = findViewById(R.id.bike5);
        bike6 = findViewById(R.id.bike6);
        bike7 = findViewById(R.id.bike7);
        bike8 = findViewById(R.id.bike8);
        bike9 = findViewById(R.id.bike9);


        bike1.setOnClickListener(v -> returnImage(R.drawable.bike1));
        bike2.setOnClickListener(v -> returnImage(R.drawable.bike2));
        bike3.setOnClickListener(v -> returnImage(R.drawable.bike3));
        bike4.setOnClickListener(v -> returnImage(R.drawable.bike4));
        bike6.setOnClickListener(v -> returnImage(R.drawable.bike6));
        bike7.setOnClickListener(v -> returnImage(R.drawable.bike7));
        bike8.setOnClickListener(v -> returnImage(R.drawable.bike8));
        bike9.setOnClickListener(v -> returnImage(R.drawable.bike9));

        bike5.setOnClickListener(v -> returnImage(R.drawable.bike5));



        String text = getIntent().getStringExtra("text_to_edit");
        if (text != null) {
            editext.setText(text);
        }

        btnOkay.setOnClickListener(v -> {
            String inputText = editext.getText().toString();
            String result = inputText;

            int selectedId = radiogrp.getCheckedRadioButtonId();

            if (selectedId == R.id.radioUpper) {
                result = inputText.toUpperCase();
            } else if (selectedId == R.id.radiolower) {
                result = inputText.toLowerCase();
            } else if (selectedId == R.id.radiorev) {
                result = new StringBuilder(inputText).reverse().toString();
            } else if (selectedId == R.id.associate) {
                result = toSentenceCase(inputText);
            }

            editext.setText(result);

            Intent intent = new Intent();
            intent.putExtra("updated_txet", result);
            setResult(RESULT_OK, intent);
            finish();
        });
    }

    private String toSentenceCase(String input){
        if (input == null || input.isEmpty()) return input;
        input = input.toLowerCase();
        return Character.toUpperCase(input.charAt(0)) + input.substring(1) ;
    }

    private void returnImage(int imageId) {
        Intent intent = new Intent();
        intent.putExtra("selected_image", imageId);
        setResult(RESULT_OK,intent);
        finish();
    }
}