package kr.ac.kopo.smartpick;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void onPhoneClick(View view) {
        String selectedModel = "";
        String imageName = "";

        int id = view.getId();
        if (id == R.id.layout_s26) {
            selectedModel = "S26";
            imageName = "s26";
        } else if (id == R.id.layout_s26_plus) {
            selectedModel = "S26_puls";
            imageName = "s26_plus";
        } else if (id == R.id.layout_s26_ultra) {
            selectedModel = "S26 Ultra";
            imageName = "s26_ultra";
        } else if (id == R.id.layout_z_fold7) {
            selectedModel = "Z Fold 7";
            imageName = "z_fold7";
        } else if (id == R.id.layout_z_flip7) {
            selectedModel = "Z Flip 7";
            imageName = "z_flip7";
        }

        Intent intent = new Intent(MainActivity.this, OptionActivity.class);
        intent.putExtra("SELECTED_MODEL", selectedModel);
        intent.putExtra("IMAGE_NAME", imageName);
        startActivity(intent);
    }
}