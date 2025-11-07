package com.example.zadaniegov;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Layout;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;

import androidx.activity.EdgeToEdge;
import androidx.annotation.ColorInt;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private Switch switchyk;
    private LinearLayout dotla;
    private Button button, button2;
    private int licznikObrazy;
    private ArrayList<Integer> listaobrazow = new ArrayList();
    private ImageView imageview2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        Switch switchyk = findViewById(R.id.switchyk);
        LinearLayout dotla = findViewById(R.id.dotla);
        Button button = findViewById(R.id.button);
        Button button2 = findViewById(R.id.button2);
        listaobrazow.add(R.drawable.lis);
        listaobrazow.add(R.drawable.piesonia);
        listaobrazow.add(R.drawable.adamietz);
        ImageView imageview2 = findViewById(R.id.imageView2);
        switchyk.setOnCheckedChangeListener(
                new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                        if (b){
                            dotla.setBackgroundColor(Color.rgb(0,0,225));
                        }
                        if (!b){
                            dotla.setBackgroundColor(Color.parseColor("#02786C"));
                        }
                    }
                }
        );
        button2.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        licznikObrazy++;
                        if (licznikObrazy == listaobrazow.size()){
                            licznikObrazy = 0;
                        }
                        imageview2.setImageResource(listaobrazow.get(licznikObrazy));
                    }
                }
        );
        button.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        licznikObrazy--;
                        if (licznikObrazy == listaobrazow.size()){
                            licznikObrazy = 0;
                        }
                        imageview2.setImageResource(listaobrazow.get(licznikObrazy));
                    }
                }
        );

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

    }
}