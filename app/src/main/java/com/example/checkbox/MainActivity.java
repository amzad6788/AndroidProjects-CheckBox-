package com.example.checkbox;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    Button buttonSubmit;
    CheckBox checkBox1;
    CheckBox checkBox2;
    CheckBox checkBox3;
    TextView textResult;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        buttonSubmit=findViewById(R.id.buttonSubmit);
        checkBox1=findViewById(R.id.checkBox1);
        checkBox2=findViewById(R.id.checkBox2);
        checkBox3=findViewById(R.id.checkBox3);
        textResult=findViewById(R.id.textResult);

        buttonSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String checkData= "" ;

         if(checkBox1.isChecked());
              checkData += checkBox1.getText()+"\n";
           if(checkBox2.isChecked());
              checkData += checkBox2.getText()+"\n";
            if(checkBox3.isChecked());
              checkData += checkBox3.getText()+"\n";

             textResult.setText(checkData);
                Toast.makeText(MainActivity.this, checkData, Toast.LENGTH_SHORT).show();


            }
        });

    }
}