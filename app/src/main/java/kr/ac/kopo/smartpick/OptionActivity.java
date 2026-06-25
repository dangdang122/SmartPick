package kr.ac.kopo.smartpick;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class OptionActivity extends AppCompatActivity {

    private String model;
    private String imageName;
    private RadioGroup radioGroupStorage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_option);

        Intent intent = getIntent();
        model = intent.getStringExtra("SELECTED_MODEL");
        imageName = intent.getStringExtra("IMAGE_NAME");

        ImageView imageView = findViewById(R.id.iv_option_phone);
        TextView tvTitle = findViewById(R.id.tv_option_title);
        RadioButton rb1TB = findViewById(R.id.rb_storage_1tb);
        radioGroupStorage = findViewById(R.id.rg_storage);
        Button btnBack = findViewById(R.id.btn_back_to_main);
        Button btnNext = findViewById(R.id.btn_to_result);

        tvTitle.setText(model);
        int resId = getResources().getIdentifier(imageName, "drawable", getPackageName());
        if (resId != 0) {
            imageView.setImageResource(resId);
        }

        if (model.equals("S26 Ultra") || model.equals("Z Fold 7")) {
            rb1TB.setVisibility(View.VISIBLE);
        } else {
            rb1TB.setVisibility(View.GONE);
        }

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int checkedId = radioGroupStorage.getCheckedRadioButtonId();
                String selectedStorage = "256GB";

                if (checkedId == R.id.rb_storage_512gb) {
                    selectedStorage = "512GB";
                } else if (checkedId == R.id.rb_storage_1tb) {
                    selectedStorage = "1TB";
                }

                Intent nextIntent = new Intent(OptionActivity.this, ResultActivity.class);
                nextIntent.putExtra("SELECTED_MODEL", model);
                nextIntent.putExtra("IMAGE_NAME", imageName);
                nextIntent.putExtra("SELECTED_STORAGE", selectedStorage);
                startActivity(nextIntent);
            }
        });
    }
}