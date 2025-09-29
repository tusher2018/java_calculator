package com.shairfinalamintusherABStdio.calculator;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.PopupMenu;

import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.widget.Toast;


import org.mariuszgromada.math.mxparser.Expression;

public class MainActivity extends AppCompatActivity {

    private TextView display;
    private StringBuilder expression = new StringBuilder();
    private boolean hasError = false;


    private SharedPreferences sharedPreferences;
    private static final String PREF_NAME = "themePref";
    private static final String THEME_KEY = "selectedTheme";







    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        // Load the selected theme before setting the content view
        sharedPreferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE);
        int selectedTheme = sharedPreferences.getInt(THEME_KEY, R.style.AppTheme_Light);
        setTheme(selectedTheme);


        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        setContentView(R.layout.activity_main);

        findViewById(R.id.menuButton).setOnClickListener(this::showPopupMenu);

        display = findViewById(R.id.display);
        display.setHorizontallyScrolling(true);



        setButtonListeners();
    }







    private void showThemeDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Choose Theme");

        String[] themes = {"Light", "Dark"};
        int checkedItem = (sharedPreferences.getInt(THEME_KEY, R.style.AppTheme_Light) == R.style.AppTheme_Light) ? 0 : 1;

        builder.setSingleChoiceItems(themes, checkedItem, (dialog, which) -> {
            int selectedTheme;
            if (which == 0) {
                selectedTheme = R.style.AppTheme_Light;
            } else {
                selectedTheme = R.style.AppTheme_Dark;
            }
            saveTheme(selectedTheme);
            applyTheme(selectedTheme);
            dialog.dismiss();
        });

        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    private void saveTheme(int theme) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putInt(THEME_KEY, theme);
        editor.apply();
    }

    private void applyTheme(int theme) {
        recreate(); // Restart the activity to apply the theme change
    }


    public void  showPopupMenu(View view) {

        PopupMenu popup = new PopupMenu(this, view);
        popup.getMenuInflater().inflate(R.menu.main_menu, popup.getMenu());



        popup.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
            @Override
            public boolean onMenuItemClick(MenuItem item) {
                int id = item.getItemId();
                Intent intent;

                if (id == R.id.theme_control) {
                    // Show dialog for theme control
                    showThemeDialog();
                    return true;
                } else if (id == R.id.menu_binary_calculator) {
                    // Handle Binary Calculator action
                    intent = new Intent(MainActivity.this, BinaryCalculatorActivity.class);
                    startActivity(intent); // Start the new activity
                    return true;
                } else if (id == R.id.menu_math_formulas) {
                    // Handle Math Formulas action
                    intent = new Intent(MainActivity.this, MathFormulasActivity.class);
                    startActivity(intent); // Start the new activity
                    return true;
                } else if (id == R.id.menu_age_calculator) {
                    // Handle Age Calculator action
                    intent = new Intent(MainActivity.this, AgeCalculatorActivity.class);
                    startActivity(intent); // Start the new activity
                    return true;
                } else if (id == R.id.menu_about_us) {
                    // Handle About Us action
                    intent = new Intent(MainActivity.this, AboutUsActivity.class);
                    startActivity(intent); // Start the new activity
                    return true;
                }


                return false;
            }
        });

        popup.show();
    }



    private void setButtonListeners() {
        int[] buttonIds = {
                R.id.button0, R.id.button1, R.id.button2, R.id.button3,
                R.id.button4, R.id.button5, R.id.button6, R.id.button7,
                R.id.button8, R.id.button9, R.id.buttonAdd, R.id.buttonSubtract,
                R.id.buttonMultiply, R.id.buttonDivide, R.id.buttonPercent,
                R.id.buttonSin, R.id.buttonCos, R.id.buttonTan, R.id.buttonPower,
                R.id.buttonRoot, R.id.buttonPi, R.id.buttonOpenBracket,
                R.id.buttonCloseBracket, R.id.buttonDot, R.id.buttonEquals,
                R.id.buttonAC, R.id.buttonDelete, R.id.buttonLog
        };

        for (int id : buttonIds) {
            Button button = findViewById(id);
            button.setOnClickListener(this::onButtonClick);
        }
    }

    private void onButtonClick(View view) {



        if (hasError) {
            expression.setLength(0); // Clear the expression
            display.setText("");
            hasError = false; // Reset error flag
        }

        Button button = (Button) view;
        String buttonText = button.getText().toString();

        if (view.getId() == R.id.buttonAC) {
            expression.setLength(0);
            display.setText("");
        } else if (view.getId() == R.id.buttonDelete) {
            if (expression.length() > 0) {
                expression.deleteCharAt(expression.length() - 1);
                display.setText(expression.toString());
            }
        } else if (view.getId() == R.id.buttonEquals) {
            balanceParentheses();
            calculateResult();
        } else if (view.getId() == R.id.buttonSin || view.getId() == R.id.buttonCos ||
                view.getId() == R.id.buttonTan || view.getId() == R.id.buttonLog) {
            expression.append(buttonText).append("(");
            display.setText(expression.toString());
        } else if (view.getId() == R.id.buttonPi) {
            expression.append(Math.PI);
            display.setText(expression.toString());
        } else if (view.getId() == R.id.buttonRoot) {
            expression.append("sqrt(");
            display.setText(expression.toString());
        } else if (view.getId() == R.id.buttonDot) {
            if (!isLastNumberContainsDecimal()) {
                expression.append(buttonText);
                display.setText(expression.toString());
            }
        } else {
            expression.append(buttonText);
            display.setText(expression.toString());
        }

        if(expression.length()>0){
            display.setMovementMethod(new ScrollingMovementMethod());
        }
    }

    private boolean isLastNumberContainsDecimal() {
        int lastOperatorIndex = Math.max(
                Math.max(expression.lastIndexOf("+"), expression.lastIndexOf("-")),
                Math.max(expression.lastIndexOf("*"), expression.lastIndexOf("/"))
        );
        lastOperatorIndex = Math.max(lastOperatorIndex, expression.lastIndexOf("("));
        lastOperatorIndex = Math.max(lastOperatorIndex, expression.lastIndexOf(")"));

        return expression.substring(lastOperatorIndex + 1).contains(".");
    }

    private void balanceParentheses() {
        int openParentheses = 0;
        int closeParentheses = 0;

        for (int i = 0; i < expression.length(); i++) {
            if (expression.charAt(i) == '(') openParentheses++;
            else if (expression.charAt(i) == ')') closeParentheses++;
        }

        while (openParentheses > closeParentheses) {
            expression.append(")");
            closeParentheses++;
        }

        display.setText(expression.toString());
    }

    private void calculateResult() {
        try {
            Expression exp = new Expression(expression.toString());
            double result = exp.calculate();

            if (Double.isNaN(result)) {
                display.setText(R.string.error);
                hasError = true;
            } else {
                String resultString;
                if (result == (long) result) {
                    resultString = String.valueOf((long) result);  // Display as an integer
                } else {
                    resultString = String.valueOf(result);  // Display as a decimal
                }

                display.setText(resultString);
                expression.setLength(0);
                expression.append(resultString);
            }
        } catch (Exception e) {
            display.setText(R.string.error);
            hasError = true;
        }
    }
}
