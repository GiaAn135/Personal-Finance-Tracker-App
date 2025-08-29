package com.example.personalfinancetracker;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class GenerateReport extends AppCompatActivity {
    private TextView textIncome, textExpense, textBalance;
    private Button btnBack;
    private DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_generate_report);

        dbHelper = new DBHelper(this);
        textIncome = findViewById(R.id.text_total_income);
        textExpense = findViewById(R.id.text_total_expense);
        textBalance = findViewById(R.id.text_balance);
        btnBack = findViewById(R.id.button_back);

        double totalIncome = dbHelper.getTotalIncome();
        double totalExpense = dbHelper.getTotalExpense();
        double balance = totalIncome - totalExpense;

        textExpense.setText("Expense: $" + totalExpense);
        textIncome.setText("Income: $" + totalIncome);
        textBalance.setText("Balance: " + (balance < 0 ? "-$" + Math.abs(balance) : "$" + balance));

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}
