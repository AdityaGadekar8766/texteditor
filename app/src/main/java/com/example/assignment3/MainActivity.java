package com.example.assignment3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText txtDemo;
    private ImageView editicon;
    private ImageView mainImg;
    ActivityResultLauncher<Intent> launcher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtDemo=findViewById(R.id.txtDemo);
        editicon=findViewById(R.id.editImg);
        mainImg=findViewById(R.id.mainImg);



        launcher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK) {
                        Intent data = result.getData();
                        if (data != null) {
                            String updatedText = data.getStringExtra("updated_txet");
                            if (updatedText != null) {
                                txtDemo.setText(updatedText);

                                // Fix cursor and focus so text is visible properly
                                txtDemo.clearFocus();
                                txtDemo.post(() -> {
                                    txtDemo.requestFocus();
                                    txtDemo.setSelection(txtDemo.getText().length());
                                });
                            }

                            int imageId = data.getIntExtra("selected_image", -1);
                            if (imageId != -1) {
                                mainImg.setImageResource(imageId);
                            }
                        }
                    }
                }
        );

        editicon.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this,
                    HomeActivity.class);
            intent.putExtra("text_to_edit", txtDemo.getText().toString());
            launcher.launch(intent);
   });
}
}
