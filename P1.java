package com.example.madp1;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private ProgressBar progBar;
    private TextView progText;
    private Button button;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        progBar = findViewById(R.id.progressBar);
        progText = findViewById(R.id.progressText);
        button = findViewById(R.id.start);
        button.setOnClickListener(v->startProgress());
    }
    private void startProgress(){
        new Thread(new Runnable() {
            @Override
            public void run() {
                for(int i = 0;i <= 100;i++){
                    try{
                        Thread.sleep(100);
                    }catch(Exception e){
                        e.printStackTrace();
                    }
                    final int prog = i;
                    runOnUiThread(()->uiUpdate(prog));
                }
            }
        }).start();
    }
    private void uiUpdate(int prog){
        progText.setText(prog + "%");
        progBar.setProgress(prog);
        if(prog>=100){
            new AlertDialog.Builder(this)
                    .setTitle("Completed")
                    .setMessage("Download Completed! 100% done")
                    .show();
            progBar.setProgress(0);
            progText.setText("0%");
        }
    }
}
