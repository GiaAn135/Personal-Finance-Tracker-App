package com.example.personalfinancetracker;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import android.text.Editable;
import android.text.TextWatcher;

public class AddTransaction extends AppCompatActivity {
    private EditText editAmount, editCategory, editDate;
    private RadioGroup radioGroupType;
    private RadioButton radioIncome, radioExpense;
    private Button btnSave;
    private DBHelper dbHelper;
    private int transactionId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_transaction);

        dbHelper = new DBHelper(this);

        editAmount = findViewById(R.id.edit_text_amount);
        editCategory = findViewById(R.id.edit_text_category);
        editDate = findViewById(R.id.edit_text_date);
        radioGroupType = findViewById(R.id.radio_group_type);
        radioIncome = findViewById(R.id.radio_income);
        radioExpense = findViewById(R.id.radio_expense);
        btnSave = findViewById(R.id.button_save);


        editAmount.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) { }

            @Override
            public void afterTextChanged(Editable s) {
                String input = s.toString();
                if (!input.isEmpty()) {
                    try {
                        Double.parseDouble(input);
                        editAmount.setError(null); // Clear error
                    } catch (NumberFormatException e) {
                        editAmount.setError("Only numbers allowed");
                    }
                } else {
                    editAmount.setError(null); // Clear error for empty
                }
            }
        });

        if (getIntent() != null && getIntent().hasExtra("id")) {
            transactionId = getIntent().getIntExtra("id", -1);
            if (transactionId != -1) {
                Transaction trans = dbHelper.getTransaction(transactionId);
                if (trans != null) {
                    editAmount.setText(String.valueOf(trans.getAmount()));
                    editCategory.setText(trans.getCategory());
                    editDate.setText(trans.getDate());
                    if ("Income".equals(trans.getType())) {
                        radioIncome.setChecked(true);
                    } else {
                        radioExpense.setChecked(true);
                    }
                }
            }
        }

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String amountStr = editAmount.getText().toString().trim();
                String category = editCategory.getText().toString().trim();
                String date = editDate.getText().toString().trim();
                String type = radioIncome.isChecked() ? "Income" : "Expense";

                if (amountStr.isEmpty() || category.isEmpty() || date.isEmpty()) {
                    Toast.makeText(AddTransaction.this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                double amount;
                try {
                    amount = Double.parseDouble(amountStr);
                } catch (NumberFormatException e) {
                    Toast.makeText(AddTransaction.this, "Invalid amount", Toast.LENGTH_SHORT).show();
                    return;
                }

                boolean success;
                if (transactionId == -1) {
                    success = dbHelper.addTransaction(amount, category, date, type);
                    Toast.makeText(AddTransaction.this, success ? "Transaction saved" : "Error saving transaction", Toast.LENGTH_SHORT).show();
                } else {
                    success = dbHelper.updateTransaction(transactionId, amount, category, date, type);
                    Toast.makeText(AddTransaction.this, success ? "Transaction updated" : "Error updating transaction", Toast.LENGTH_SHORT).show();
                }
                finish();
            }
        });
    }
}
