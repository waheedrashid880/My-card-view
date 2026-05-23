package com.example.cardview;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.cardview.Adapter.SeriesAdapter;
import com.example.cardview.Model.SeriesModel;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);

        ArrayList<SeriesModel> arrlist = new ArrayList<>();

        arrlist.add(new SeriesModel(R.drawable.from, "from"));
        arrlist.add(new SeriesModel(R.drawable.piece, "piece"));
        arrlist.add(new SeriesModel(R.drawable.vincenzo, "vincenzo"));

        SeriesAdapter adapter = new SeriesAdapter(this, arrlist);
        recyclerView.setAdapter(adapter);

        LinearLayoutManager layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        recyclerView.setLayoutManager(layoutManager);
    }
}