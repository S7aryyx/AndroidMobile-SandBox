package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import kotlin.TuplesKt;

public class MainActivity extends AppCompatActivity {

    public Button btn_show;
    public TextView textView_title;
    public TextView textView_price;
    public TextView textView_quantity;
    public EditText editText_login;
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        btn_show = findViewById(R.id.btn_show);
        textView_title = findViewById(R.id.product_title);
        textView_price = findViewById(R.id.product_price);
        textView_quantity = findViewById(R.id.product_quantity);
        editText_login = findViewById(R.id.editText_login);

        btn_show.setOnClickListener(click ->
        {
            btn_show_click();
        });
    }

    void btn_show_click()
    {
        Toast.makeText(this,"Кнопка нажата!",Toast.LENGTH_SHORT).show();
        textView_title.setText("НОВОЕ НАЗВАНИЕ");
        textView_price.setText("НОВАЯ ЦЕНА");
        textView_quantity.setText("НОВОЕ КОЛИЧЕСТВО");

        //setText(ПРИНИМАЕТ ВСЕГДА STRING)
        double price = 2000.200;
        String str_price = String.valueOf(price);

        Toast.makeText(this,"Цена прогрузилась!",Toast.LENGTH_LONG).show();
        textView_price.setText(str_price);


        btn_show.setText("Новый текст для кнопки");
    }
}

