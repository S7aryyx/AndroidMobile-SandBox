package com.example.myapplication;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.widget.TextViewKt;

import java.util.ArrayList;

import kotlin.TuplesKt;

public class MainActivity extends AppCompatActivity {
    Button btn_send;
    EditText edt_name;
    EditText edt_surname;
    EditText edt_patronymic;

    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btn_send = findViewById(R.id.btn_send);
        edt_name = findViewById(R.id.edt_name);
        edt_surname = findViewById(R.id.edt_surname);
        edt_patronymic = findViewById(R.id.edt_patronymic);

        btn_send.setVisibility(Button.INVISIBLE);

        TextWatcher watcher = new TextWatcher()
        {

            @Override
            //['В','а','с','я'] -> start = 0, before = 3 , count = 4
            public void beforeTextChanged(CharSequence s,int start,int before , int count)
            {
                //Текст который был в поле - изменился (Сигнал отправляется в МОМЕНТ изменения)
            }
            @Override
            public void onTextChanged(CharSequence s,int start,int before , int count)
            {
                check_data(); //Проверяем заполнены ли ВСЕ 3 поля. в take_data -> есть проверка, всех 3х полей одновремемнно
                //после которой КНОПКА начнёт своё отображение
            }
            @Override
            public void afterTextChanged(Editable s)
            {
                check_data();
            }
        };

        edt_name.addTextChangedListener(watcher);
        edt_surname.addTextChangedListener(watcher);
        edt_patronymic.addTextChangedListener(watcher);

        btn_send.setOnClickListener(v -> {
            ArrayList<String> user_data = new ArrayList<String>();
            user_data.add(edt_name.getText().toString());
            user_data.add(edt_surname.getText().toString());
            user_data.add(edt_patronymic.getText().toString());

            Toast.makeText(this,"Данные заполнены",Toast.LENGTH_LONG).show();
        });
    }

    protected void check_data()
    {
        String name = edt_name.getText().toString();
        String surname = edt_surname.getText().toString();
        String patronymic = edt_patronymic.getText().toString();

        if (!name.isEmpty() && !surname.isEmpty() && !patronymic.isEmpty())
        {
            btn_send.setVisibility(Button.VISIBLE); //ВИДНО
        }
        else
        {
            btn_send.setVisibility(Button.INVISIBLE); //СКРЫТО
        }
    }
}

