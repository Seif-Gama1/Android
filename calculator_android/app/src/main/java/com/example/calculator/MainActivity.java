package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
    private EditText display;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        display = findViewById(R.id.display);
        int[] ids = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9,

                R.id.btnPlus,
                R.id.btnMinus,
                R.id.btnMultiply,
                R.id.btnDivide,

                R.id.btnDot,
                R.id.btnClear,
                R.id.btnEquals
        };
        for (int id : ids)
            findViewById(id).setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        Button b = (Button) v;
        String text = b.getText().toString();
        switch (text) {
            case "C":
                display.setText("");
                break;
            case "=":
                try {
                    String expr = display.getText()
                            .toString()
                            .replace("×", "*")
                            .replace("÷", "/");

                    double ans = ExpressionEvaluator.evaluate(expr);

                    if (ans == (long) ans)
                        display.setText(String.valueOf((long) ans));
                    else
                        display.setText(String.valueOf(ans));
                }
                catch (ArithmeticException e) {
                    display.setText("Cannot divide by zero");
                }
                catch (Exception e) {
                    display.setText("Invalid Expression");
                }

                break;
            default:
                display.append(text);
        }
    }
}