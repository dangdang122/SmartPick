package kr.ac.kopo.smartpick;

import android.content.Intent;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        Intent intent = getIntent();
        String model = intent.getStringExtra("SELECTED_MODEL");
        String imageName = intent.getStringExtra("IMAGE_NAME");
        String storage = intent.getStringExtra("SELECTED_STORAGE");

        TextView tvInfo = findViewById(R.id.tv_final_info);
        TextView tvOriginalPrice = findViewById(R.id.tv_original_price);
        TextView tvDiscountRate = findViewById(R.id.tv_discount_rate);
        TextView tvFinalPrice = findViewById(R.id.tv_final_price);
        ImageView imageView = findViewById(R.id.iv_final_phone);
        Button btnBack = findViewById(R.id.btn_back_to_option);

        tvInfo.setText(model + " " + storage);
        tvOriginalPrice.setPaintFlags(tvOriginalPrice.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);

        int resId = getResources().getIdentifier(imageName, "drawable", getPackageName());
        if (resId != 0) {
            imageView.setImageResource(resId);
        }

        String originalPrice = "0";
        String discountRate = "0%";
        String finalPrice = "0";

        if (model.equals("S26 Ultra")) {
            if (storage.equals("256GB")) {
                originalPrice = "1,797,400";
                discountRate = "10%";
                finalPrice = "1,617,660";
            } else if (storage.equals("512GB")) {
                originalPrice = "2,050,400";
                discountRate = "12%";
                finalPrice = "1,804,352";
            } else if (storage.equals("1TB")) {
                originalPrice = "2,545,400";
                discountRate = "9%";
                finalPrice = "2,316,300";
            }
        } else if (model.equals("Z Fold 7")) {
            if (storage.equals("256GB")) {
                originalPrice = "2,379,300";
                discountRate = "8%";
                finalPrice = "2,188,956";
            } else if (storage.equals("512GB")) {
                originalPrice = "2,632,300";
                discountRate = "10%";
                finalPrice = "2,369,070";
            } else if (storage.equals("1TB")) {
                originalPrice = "3,127,300";
                discountRate = "12%";
                finalPrice = "2,752,024";
            }
        } else if (model.equals("S26")) {
            if (storage.equals("256GB")) {
                originalPrice = "1,254,000";
                discountRate = "5%";
                finalPrice = "1,191,300";
            } else if (storage.equals("512GB")) {
                originalPrice = "1,507,000";
                discountRate = "7%";
                finalPrice = "1,401,510";
            }
        } else if (model.equals("S26_puls")) {
            if (storage.equals("256GB")) {
                originalPrice = "1,452,000";
                discountRate = "6%";
                finalPrice = "1,364,880";
            } else if (storage.equals("512GB")) {
                originalPrice = "1,705,000";
                discountRate = "8fg%";
                discountRate = "8%";
                finalPrice = "1,568,600";
            }
        } else if (model.equals("Z Flip 7")) {
            if (storage.equals("256GB")) {
                originalPrice = "1,485,000";
                discountRate = "6%";
                finalPrice = "1,395,900";
            } else if (storage.equals("512GB")) {
                originalPrice = "1,643,400";
                discountRate = "8fg%";
                discountRate = "8%";
                finalPrice = "1,511,928";
            }
        }

        tvOriginalPrice.setText(originalPrice + " Won");
        tvDiscountRate.setText(discountRate + " ");
        tvFinalPrice.setText(finalPrice + " Won");

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}