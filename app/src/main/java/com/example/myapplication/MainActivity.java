package com.example.myapplication;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;
import java.util.Date;

public class MainActivity extends AppCompatActivity {

    Button button;
    TimePicker timePicker;
    DatePicker datePicker;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        button = findViewById(R.id.button);
        timePicker = findViewById(R.id.zegar);
        datePicker = findViewById(R.id.kalendarz);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int godzina = timePicker.getHour();
                int minuta = timePicker.getMinute();
                int rok = datePicker.getYear();
                Toast.makeText(MainActivity.this,
                        "godzina: "+godzina+" minuta: "+minuta+" rok: "+rok, Toast.LENGTH_SHORT).show();
                Date date = new Date();
                Toast.makeText(MainActivity.this, ""+date, Toast.LENGTH_SHORT).show();
                Calendar calendar = Calendar.getInstance();
                calendar.set(Calendar.YEAR, datePicker.getYear());
                calendar.set(Calendar.MINUTE, timePicker.getMinute());
                Toast.makeText(MainActivity.this, ""+calendar.get(calendar.YEAR), Toast.LENGTH_SHORT).show();

            }
        });
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DatePickerDialog datePickerDialog = new DatePickerDialog(
                        MainActivity.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker datePicker, int i, int i1, int i2) {
                                Toast.makeText(MainActivity.this,
                                        "rok: "+i+" miesiac: "+(i1 + 1)+" dzien "+i2,
                                        Toast.LENGTH_SHORT).show();

                            }
                        },
                        2000, 4, 3
                );
                datePickerDialog.show();

            }
        });

    }
}