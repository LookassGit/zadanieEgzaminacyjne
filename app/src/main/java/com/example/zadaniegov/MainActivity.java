package com.example.zadaniegov;

import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private Switch switchyk;
    private LinearLayout dotla;
    private Button button, button2;
    private int licznikObrazy = 0; // Zainicjuj licznik od 0
    private ArrayList<Integer> listaobrazow = new ArrayList<>();
    private ImageView imageview2;
    private EditText numerEditText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        switchyk = findViewById(R.id.switchyk);
        dotla = findViewById(R.id.dotla);
        button = findViewById(R.id.button);
        button2 = findViewById(R.id.button2);
        imageview2 = findViewById(R.id.imageView2);
        listaobrazow.add(R.drawable.lis);
        listaobrazow.add(R.drawable.piesonia);
        listaobrazow.add(R.drawable.adamietz);
        numerEditText = findViewById(R.id.numerEditText);

        switchyk.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
                if (isChecked) {
                    dotla.setBackgroundColor(Color.rgb(0, 0, 225));
                } else {
                    dotla.setBackgroundColor(Color.parseColor("#02786C"));
                }
            }
        });

        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                licznikObrazy++;
                if (licznikObrazy >= listaobrazow.size()) {
                    licznikObrazy = 0;
                }
                imageview2.setImageResource(listaobrazow.get(licznikObrazy));
            }
        });


        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                licznikObrazy--;
                if (licznikObrazy < 0) {
                    licznikObrazy = listaobrazow.size() - 1;
                }
                imageview2.setImageResource(listaobrazow.get(licznikObrazy));
            }
        });
       numerEditText.setOnKeyListener(new View.OnKeyListener() {
           @Override
           public boolean onKey(View v, int keyCode, KeyEvent event) {
               String wpisanyNumer = numerEditText.getText().toString();

               if (wpisanyNumer.equals("1")) {
                   imageview2.setImageResource(listaobrazow.get(0));
                   licznikObrazy = 0;
               } else if (wpisanyNumer.equals("2")) {
                   imageview2.setImageResource(listaobrazow.get(1));
                   licznikObrazy = 1;
               } else if (wpisanyNumer.equals("3")) {
                   imageview2.setImageResource(listaobrazow.get(2));
                   licznikObrazy = 2;
               }
               return false;

           }
       });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}