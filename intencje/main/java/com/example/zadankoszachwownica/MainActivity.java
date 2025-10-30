package com.example.zadankoszachwownica;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);


   Button mybutton1 =  findViewById(R.id.button);
        Button mybutton2 =  findViewById(R.id.button4);
        Button mybutton3 =  findViewById(R.id.button5);


        mybutton1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this,MainActivity2.class);
                 startActivity(intent);

                         }
        });


        mybutton2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                TextView text = findViewById(R.id.editTextText);
               var tekst =  text.getText();
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("http://"+tekst));
                startActivity(intent);
            }
        });

        mybutton3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                TextView text = findViewById(R.id.editTextText);
                var tekst =  text.getText();
                Intent intent = new Intent(MainActivity.this,MainActivity3.class);
                startActivity(intent);
            }
        });




        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}