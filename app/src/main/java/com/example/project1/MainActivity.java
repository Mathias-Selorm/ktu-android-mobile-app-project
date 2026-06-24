package com.example.project1;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.productRecyclerView);
        recyclerView.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        );

       List<Product> productList = new ArrayList<>();
productList.add(new Product("Smartphone", "GH₵ 2,400", R.drawable.phone));
productList.add(new Product("Asano AS-202-G Microwave", "GH₵ 652", R.drawable.microwave));
productList.add(new Product("Men's Fashion Sandals", "GH₵ 75", R.drawable.sandals));
productList.add(new Product("JBL Speaker", "GH₵ 350", R.drawable.jbl));

        ProductAdapter adapter = new ProductAdapter(productList);
        recyclerView.setAdapter(adapter);
    }
}