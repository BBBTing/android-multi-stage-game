package com.example.assianment;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class RecordsActivity extends AppCompatActivity {
    private TextView tvResult;
    String dataStr;

    @Override
    protected void onCreate(Bundle savedInstanceState) {//when creating view, show the ranking from db
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_records);
        tvResult = findViewById(R.id.tvResult);
        DBHelper dbh = new DBHelper();
        dataStr = dbh.query();
        tvResult.setText(dataStr);
    }
}