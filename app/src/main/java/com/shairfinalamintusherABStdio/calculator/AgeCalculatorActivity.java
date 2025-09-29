package com.shairfinalamintusherABStdio.calculator;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class AgeCalculatorActivity extends AppCompatActivity {

    private TextView tvDisplayAge, tvAgeDifference;
    private Calendar dob, secondDob, today;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_age_calculator);

        Button btnSelectDob = findViewById(R.id.btn_select_dob);
        Button btnSelectSecondDob = findViewById(R.id.btn_select_second_dob);
        tvDisplayAge = findViewById(R.id.tv_display_age);
        tvAgeDifference = findViewById(R.id.tv_age_difference);

        today = Calendar.getInstance();

        btnSelectDob.setOnClickListener(v -> showDatePicker(true));
        btnSelectSecondDob.setOnClickListener(v -> showDatePicker(false));
    }

    private void showDatePicker(boolean isFirst) {
        Calendar calendar = Calendar.getInstance();
        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view, year, month, dayOfMonth) -> {
                    if (isFirst) {
                        dob = Calendar.getInstance();
                        dob.set(year, month, dayOfMonth);
                        calculateAge();
                    } else {
                        secondDob = Calendar.getInstance();
                        secondDob.set(year, month, dayOfMonth);
                        calculateAgeDifference();
                    }
                },
                calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH));
        datePickerDialog.show();
    }

    private void calculateAge() {
        if (dob == null) {
            Toast.makeText(this, "Please select your Date of Birth", Toast.LENGTH_SHORT).show();
            return;
        }
        int years = today.get(Calendar.YEAR) - dob.get(Calendar.YEAR);
        int months = today.get(Calendar.MONTH) - dob.get(Calendar.MONTH);
        int days = today.get(Calendar.DAY_OF_MONTH) - dob.get(Calendar.DAY_OF_MONTH);

        // Adjust if today's date is before the birth date in the current year
        if (days < 0) {
            months--;
            days += dob.getActualMaximum(Calendar.DAY_OF_MONTH);
        }
        if (months < 0) {
            years--;
            months += 12;
        }

        tvDisplayAge.setText("Your Age: " + years + " years, " + months + " months, " + days + " days");
    }

    private void calculateAgeDifference() {
        if (dob == null || secondDob == null) {
            Toast.makeText(this, "Please select both dates", Toast.LENGTH_SHORT).show();
            return;
        }
        int years1 = today.get(Calendar.YEAR) - dob.get(Calendar.YEAR);
        int months1 = today.get(Calendar.MONTH) - dob.get(Calendar.MONTH);
        int days1 = today.get(Calendar.DAY_OF_MONTH) - dob.get(Calendar.DAY_OF_MONTH);

        if (days1 < 0) {
            months1--;
            days1 += dob.getActualMaximum(Calendar.DAY_OF_MONTH);
        }
        if (months1 < 0) {
            years1--;
            months1 += 12;
        }

        int years2 = today.get(Calendar.YEAR) - secondDob.get(Calendar.YEAR);
        int months2 = today.get(Calendar.MONTH) - secondDob.get(Calendar.MONTH);
        int days2 = today.get(Calendar.DAY_OF_MONTH) - secondDob.get(Calendar.DAY_OF_MONTH);

        if (days2 < 0) {
            months2--;
            days2 += secondDob.getActualMaximum(Calendar.DAY_OF_MONTH);
        }
        if (months2 < 0) {
            years2--;
            months2 += 12;
        }

        int diffYears = Math.abs(years1 - years2);
        int diffMonths = Math.abs(months1 - months2);
        int diffDays = Math.abs(days1 - days2);

        tvAgeDifference.setText("Age Difference: " + diffYears + " years, " + diffMonths + " months, " + diffDays + " days");
    }
}
