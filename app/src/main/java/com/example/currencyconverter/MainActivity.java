package com.example.currencyconverter;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText amount;
    Spinner fromCurrency, toCurrency;
    TextView result;

    String[] currencies = {"INR", "USD", "JPY", "EUR"};

    double[][] rates = {
            {1, 0.012, 1.6, 0.011},   // INR
            {83, 1, 133, 0.92},      // USD
            {0.63, 0.0075, 1, 0.0069}, // JPY
            {90, 1.08, 145, 1}       // EUR
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        amount = findViewById(R.id.amount);
        fromCurrency = findViewById(R.id.fromCurrency);
        toCurrency = findViewById(R.id.toCurrency);
        result = findViewById(R.id.result);

        Button convertBtn = findViewById(R.id.convertBtn);
        Button settingsBtn = findViewById(R.id.settingsBtn);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                currencies
        );

        fromCurrency.setAdapter(adapter);
        toCurrency.setAdapter(adapter);

        convertBtn.setOnClickListener(v -> convertCurrency());

        settingsBtn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SettingsActivity.class);
            startActivity(intent);
        });
    }

    private void convertCurrency() {
        String input = amount.getText().toString();

        if (input.isEmpty()) {
            result.setText("Enter amount");
            return;
        }

        double value = Double.parseDouble(input);

        int from = fromCurrency.getSelectedItemPosition();
        int to = toCurrency.getSelectedItemPosition();

        double converted = value * rates[from][to];

        result.setText("Converted: " + converted);
    }
}