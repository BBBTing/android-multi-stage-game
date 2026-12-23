package com.example.assianment;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class RankingActivity extends AppCompatActivity {
    protected RecyclerView recyclerView;
    protected MyAdapter myAdapter;
    String [] dataArray;
    MyThread myThread;
    String url = "https://ranking-mobileasignment-wlicpnigvf.cn-hongkong.fcapp.run";

    private TextView selection;
    @Override
    protected void onCreate(Bundle savedInstanceState) { //when creating view, show the ranking from db
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ranking);

        recyclerView = findViewById(R.id.recyclerview);
        selection = findViewById(R.id.selection);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        //dataArray = getResources().getStringArray(R.array.planets_array);
        myThread = new MyThread(url);
        myThread.fetchJSON();
        while (myThread.parsingComplete);
        dataArray = myThread.getList();
        myAdapter = new MyAdapter(this, dataArray);
        recyclerView.setAdapter(myAdapter);

        myAdapter.setItemClickListener(new OnRecyclerViewClickListener() {
            @Override
            public void onItemClickListtener(View view) {
                int positer = recyclerView.getChildAdapterPosition(view);
                selection.setText(getString(R.string.planets)+dataArray[positer]);
            }
        });
    }
}