package com.example.madp1;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        EditText message = findViewById(R.id.Message);
        Button btn1 = findViewById(R.id.start);
        btn1.setOnClickListener(v->{
            String mes = message.getText().toString();
            Intent i = new Intent(this, SecondActivity.class);
            i.putExtra("message", mes);
            startActivity(i);
        });
    }
}

/*
package com.example.madp1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.second_activity);
        TextView text1 = findViewById(R.id.something);
        Intent i = getIntent();
        text1.setText(i.getStringExtra("message"));
    }
}
*/
