package com.example.calc;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.HashMap;
import java.util.Map;
import java.util.function.DoubleBinaryOperator;

public class MainActivity extends AppCompatActivity {

    TextView txtExpression;
    EditText editText;
    double first = 0;
    boolean newNumber = true;
    DoubleBinaryOperator op;

    Map<String, DoubleBinaryOperator> ops = new HashMap<String, DoubleBinaryOperator>() {{
        put("+", (a,b)->a+b);
        put("-", (a,b)->a-b);
        put("*", (a,b)->a*b);
        put("÷", (a,b)->a/b);
        put("%", (a,b)->a/b);
        put("+/-", (a,b)->a/b);
    }};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        editText = findViewById(R.id.txtResult);
        txtExpression = findViewById(R.id.txtExpression);
    }

    @SuppressLint("SetTextI18n")
    public void click(View v){



        String val = ((Button)v).getText().toString();
        String num = editText.getText().toString();

        if(val.matches("[0-9\\.]")){
            editText.setText(newNumber ? val : num + val);
            newNumber = false;
            return;
        }


        if(val.equals("C")){
            editText.setText("0");
            txtExpression.setText("");
            first = 0;
            op = null;
            newNumber = true;
            return;
        }


        if(ops.containsKey(val)){
            first = Double.parseDouble(num);
            op = ops.get(val);
            newNumber = true;
            txtExpression.setText(num + " " + val);
            return;
        }


        if(val.equals("=") && op != null){
            double second = Double.parseDouble(num);
            double result = op.applyAsDouble(first, second);
            editText.setText(String.valueOf(result));
            txtExpression.setText(first + " " + getOpSymbol(op.toString()) + " " + second + " =");
            newNumber = true;
        }
    }

    private String getOpSymbol(String op) {
        switch(op) {
            case "+": return "+";
            case "-": return "-";
            case "*": return "×";
            case "/": return "÷";
            default: return "?";
        }
    }
}