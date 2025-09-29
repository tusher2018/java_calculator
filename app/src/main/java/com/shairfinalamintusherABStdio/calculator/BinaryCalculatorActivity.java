package com.shairfinalamintusherABStdio.calculator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.MessageFormat;

public class BinaryCalculatorActivity extends AppCompatActivity {

    private EditText inputNumber;
    private Spinner inputFormatSpinner;
    private TextView decimalOutput, binaryOutput, octalOutput, hexOutput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_binary_calculator);

        inputNumber = findViewById(R.id.inputId);
        inputFormatSpinner = findViewById(R.id.inputFormatSpinner);
        decimalOutput = findViewById(R.id.decimalOutput);
        binaryOutput = findViewById(R.id.binaryOutput);
        octalOutput = findViewById(R.id.octalOutput);
        hexOutput = findViewById(R.id.hexOutput);

        Button convertButton = findViewById(R.id.convertButton);
        convertButton.setOnClickListener(v -> convertNumber());
    }

    private void convertNumber() {
        String input = inputNumber.getText().toString();
        if (input.isEmpty()) {
            Toast.makeText(this, "Please enter a number", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int base = getBaseFromSpinner();
            int decimalValue = Integer.parseInt(input, base);

            decimalOutput.setText(MessageFormat.format("Decimal: {0}", decimalValue));
            binaryOutput.setText(MessageFormat.format("Binary: {0}", Integer.toBinaryString(decimalValue)));
            octalOutput.setText(MessageFormat.format("Octal: {0}", Integer.toOctalString(decimalValue)));
            hexOutput.setText(MessageFormat.format("Hexadecimal: {0}", Integer.toHexString(decimalValue).toUpperCase()));

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid number for the selected format", Toast.LENGTH_SHORT).show();
        }
    }

    private int getBaseFromSpinner() {
        String format = inputFormatSpinner.getSelectedItem().toString();
        switch (format) {
            case "Binary":
                return 2;
            case "Octal":
                return 8;
            case "Hexadecimal":
                return 16;
            default:
                return 10;
        }
    }
}
