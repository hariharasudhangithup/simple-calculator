package com.example.calculator1;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends Activity implements View.OnClickListener {

    private static final int[] BUTTON_IDS = {
        R.id.b0, R.id.b1, R.id.b2, R.id.b3, R.id.b4,
        R.id.b5, R.id.b6, R.id.b7, R.id.b8, R.id.b9,
        R.id.bDot, R.id.bAdd, R.id.bSub, R.id.bMul,
        R.id.bDiv, R.id.bEq, R.id.bClear
    };

    private static final String DIV = "\u00F7";
    private static final String MUL = "\u00D7";

    private TextView display;
    private String current = "0";
    private String operator = "";
    private double firstNumber = 0;
    private boolean newEntry = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        display = (TextView) findViewById(R.id.display);

        for (int i = 0; i < BUTTON_IDS.length; i++) {
            View b = findViewById(BUTTON_IDS[i]);
            b.setOnClickListener(this);
        }
    }

    @Override
    public void onClick(View v) {
        String t = ((Button) v).getText().toString();

        if (current.equals("Error")) {
            resetAll();
        }

        if (t.equals("C")) {
            resetAll();
        } else if (t.equals(".")) {
            if (newEntry) {
                current = "0.";
                newEntry = false;
            } else if (!current.contains(".")) {
                current = current + ".";
            }
        } else if (t.equals("+") || t.equals("-") || t.equals(MUL) || t.equals(DIV)) {
            if (!operator.equals("") && !newEntry) {
                calculate();
            }
            if (!current.equals("Error")) {
                firstNumber = parse(current);
                operator = t;
                newEntry = true;
            }
        } else if (t.equals("=")) {
            if (!operator.equals("") && !newEntry) {
                calculate();
                operator = "";
                newEntry = true;
            }
        } else {
            if (newEntry) {
                current = t;
                newEntry = false;
            } else if (current.equals("0")) {
                current = t;
            } else {
                current = current + t;
            }
        }

        display.setText(current);
    }

    private void calculate() {
        double second = parse(current);
        double result = 0;

        if (operator.equals("+")) {
            result = firstNumber + second;
        } else if (operator.equals("-")) {
            result = firstNumber - second;
        } else if (operator.equals(MUL)) {
            result = firstNumber * second;
        } else if (operator.equals(DIV)) {
            if (second == 0) {
                current = "Error";
                operator = "";
                newEntry = true;
                return;
            }
            result = firstNumber / second;
        }

        firstNumber = result;
        current = format(result);
    }

    private double parse(String s) {
        try {
            return Double.parseDouble(s);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private String format(double d) {
        DecimalFormat df = new DecimalFormat("0.########",
                new DecimalFormatSymbols(Locale.US));
        return df.format(d);
    }

    private void resetAll() {
        current = "0";
        operator = "";
        firstNumber = 0;
        newEntry = true;
    }
}
