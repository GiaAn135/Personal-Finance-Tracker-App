package com.example.personalfinancetracker;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.content.Intent;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;
import java.util.List;

public class ViewTransactions extends AppCompatActivity {
    private ListView listView;
    private Button btnDelete, btnEdit;
    private DBHelper dbHelper;
    private List<Transaction> transactionsList;
    private ArrayAdapter<Transaction> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_transactions);
        dbHelper = new DBHelper(this);
        listView = findViewById(R.id.list_view_transactions);
        btnDelete = findViewById(R.id.button_delete);
        btnEdit = findViewById(R.id.button_edit);
        transactionsList = dbHelper.getAllTransactions();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_single_choice, transactionsList);
        listView.setAdapter(adapter);
        listView.setChoiceMode(ListView.CHOICE_MODE_SINGLE);

        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int position = listView.getCheckedItemPosition();
                if (position == ListView.INVALID_POSITION) {
                    Toast.makeText(ViewTransactions.this, "Please select a transaction!", Toast.LENGTH_SHORT).show();
                    return;
                }
                Transaction selected = transactionsList.get(position);
                dbHelper.deleteTransaction(selected.getId());
                transactionsList.remove(position);
                adapter.notifyDataSetChanged();
                listView.clearChoices();
                Toast.makeText(ViewTransactions.this, "Transaction deleted", Toast.LENGTH_SHORT).show();
            }
        });

        btnEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int position = listView.getCheckedItemPosition();
                if (position == ListView.INVALID_POSITION) {
                    Toast.makeText(ViewTransactions.this, "Please select a transaction!", Toast.LENGTH_SHORT).show();
                    return;
                }
                Transaction selected = transactionsList.get(position);
                Intent intent = new Intent(ViewTransactions.this, AddTransaction.class);
                intent.putExtra("id", selected.getId());
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        transactionsList.clear();
        transactionsList.addAll(dbHelper.getAllTransactions());
        adapter.notifyDataSetChanged();
        listView.clearChoices();
    }
}


