package com.example.englishgrammerplus;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class OnlineSession extends AppCompatActivity {

    RecyclerView recyclerView;
    Adapter adapter;
    List<HashMap<String,String>> list;
    HashMap<String,String> hashMap;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_online_session);

        Window window = getWindow();
        window.setStatusBarColor(ContextCompat.getColor(OnlineSession.this, R.color.main_color2));
        window.setNavigationBarColor(ContextCompat.getColor(OnlineSession.this, R.color.main_color));

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));


        loadData();
        adapter=new Adapter();
        recyclerView.setAdapter(adapter);
    }
    public void loadData(){
        list=new ArrayList<>();
        hashMap=new HashMap<>();
        hashMap.put("title","Noun");
        hashMap.put("link","file:///android_asset/noun2.html");
        list.add(hashMap);

        hashMap=new HashMap<>();
        hashMap.put("title","Group Verb");
        hashMap.put("link","file:///android_asset/group2.html");
        list.add(hashMap);

        hashMap=new HashMap<>();
        hashMap.put("title","Correction");
        hashMap.put("link","file:///android_asset/correction2.html");
        list.add(hashMap);

        hashMap=new HashMap<>();
        hashMap.put("title","Right form of verbs");
        hashMap.put("link","file:///android_asset/verb2.html");
        list.add(hashMap);


        //uncompleted
        hashMap=new HashMap<>();
        hashMap.put("title","Appropriate Preposition");
        hashMap.put("link","file:///android_asset/appropriate_preposition.html");
        list.add(hashMap);

        hashMap=new HashMap<>();
        hashMap.put("title","Tag Question");
        hashMap.put("link","file:///android_asset/tag.html");
        list.add(hashMap);

        hashMap=new HashMap<>();
        hashMap.put("title","Modals Auxiliaries");
        hashMap.put("link","file:///android_asset/modals.html");
        list.add(hashMap);

        hashMap=new HashMap<>();
        hashMap.put("title","Inversions");
        hashMap.put("link","file:///android_asset/inversion.html");
        list.add(hashMap);

        hashMap=new HashMap<>();
        hashMap.put("title","Formation of Words");
        hashMap.put("link","file:///android_asset/formation.html");
        list.add(hashMap);
    }

    public  class Adapter extends  RecyclerView.Adapter<Adapter.OnlineContentViewHolder>{

        @NonNull
        @Override
        public OnlineContentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            LayoutInflater layoutInflater=LayoutInflater.from(OnlineSession.this);
            View view=layoutInflater.inflate(R.layout.item_online_session,parent,false);
            return new OnlineContentViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull OnlineContentViewHolder holder, int position) {
            hashMap = list.get(position);
            String title = hashMap.get("title");
            String link = hashMap.get("link");


            holder.button.setText(title);

            holder.button.setOnClickListener(v -> {
                Note.onlineUrl=link;
                Intent intent = new Intent(OnlineSession.this, Note.class);
                startActivity(intent);
            });
        }

        @Override
        public int getItemCount() {
            return list.size();
        }

        public class OnlineContentViewHolder extends RecyclerView.ViewHolder{
            Button button;
            public OnlineContentViewHolder(@NonNull View itemView) {
                super(itemView);
                button = itemView.findViewById(R.id.button);
            }
        }
    }
}