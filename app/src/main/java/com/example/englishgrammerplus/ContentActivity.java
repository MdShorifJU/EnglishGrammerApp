package com.example.englishgrammerplus;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.HashMap;

public class ContentActivity extends AppCompatActivity {

    ArrayList<HashMap<String, String>> arrayList;
    HashMap<String,String> hashMap;
    RecyclerView recyclerView;
    Adapter adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_content);

        Window window = getWindow();
        window.setStatusBarColor(ContextCompat.getColor(ContentActivity.this, R.color.main_color2));
        window.setNavigationBarColor(ContextCompat.getColor(ContentActivity.this, R.color.main_color));

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        loadData();

        adapter = new Adapter();
        recyclerView.setAdapter(adapter);
    }
    private void loadData() {
        arrayList = new ArrayList<>();

        //complete
        hashMap = new HashMap<>();
        hashMap.put("title","Parts of speech");
        hashMap.put("link", "file:///android_asset/partOfSpeech.html");
        arrayList.add(hashMap);

        //complete
        hashMap = new HashMap<>();
        hashMap.put("title","Sentence and its type");
        hashMap.put("link", "file:///android_asset/sentence.html");
        arrayList.add(hashMap);

        //complete
        hashMap = new HashMap<>();
        hashMap.put("title","Articles");
        hashMap.put("link", "file:///android_asset/article.html");
        arrayList.add(hashMap);

        //complete
        hashMap = new HashMap<>();
        hashMap.put("title","All rules of Noun");
        hashMap.put("link", "file:///android_asset/noun.html");
        arrayList.add(hashMap);


        //incomplete
        hashMap = new HashMap<>();
        hashMap.put("title","Pronoun Reference");
        hashMap.put("link", "file:///android_asset/PronounReferences.html");
        arrayList.add(hashMap);

        //complete
        hashMap = new HashMap<>();
        hashMap.put("title","Verb");
        hashMap.put("link", "file:///android_asset/verbs.html");
        arrayList.add(hashMap);

        //complete
        hashMap = new HashMap<>();
        hashMap.put("title","Adjective");
        hashMap.put("link", "file:///android_asset/adjective.html");
        arrayList.add(hashMap);

        //complete
        hashMap = new HashMap<>();
        hashMap.put("title","Adverb");
        hashMap.put("link", "file:///android_asset/adverb.html");
        arrayList.add(hashMap);

        //complete
        hashMap = new HashMap<>();
        hashMap.put("title","Preposition");
        hashMap.put("link", "file:///android_asset/preposition.html");
        arrayList.add(hashMap);

        //complete
        hashMap = new HashMap<>();
        hashMap.put("title","Conjunction");
        hashMap.put("link", "file:///android_asset/conjunction.html");
        arrayList.add(hashMap);

        //complete
        hashMap = new HashMap<>();
        hashMap.put("title","Interjection");
        hashMap.put("link", "file:///android_asset/interjection.html");
        arrayList.add(hashMap);


        //complete
        hashMap = new HashMap<>();
        hashMap.put("title","Tense");
        hashMap.put("link", "file:///android_asset/tense.html");
        arrayList.add(hashMap);


        //complete
        hashMap = new HashMap<>();
        hashMap.put("title","Completing Sentence");
        hashMap.put("link", "file:///android_asset/completingSentence.html");
        arrayList.add(hashMap);



        //complete
        hashMap = new HashMap<>();
        hashMap.put("title","Right form of verbs");
        hashMap.put("link", "file:///android_asset/rightForm.html");
        arrayList.add(hashMap);


        //complete
        hashMap = new HashMap<>();
        hashMap.put("title","Voice Change");
        hashMap.put("link", "file:///android_asset/voiceChange.html");
        arrayList.add(hashMap);

        //complete
        hashMap = new HashMap<>();
        hashMap.put("title","Transformation of Sentence");
        hashMap.put("link", "file:///android_asset/simple.html");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("title","Narration");
        hashMap.put("link", "file:///android_asset/narration.html");
        arrayList.add(hashMap);


        hashMap = new HashMap<>();
        hashMap.put("title","Changes of Degree");
        hashMap.put("link", "file:///android_asset/changeDegree.html");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("title","Sentence Connectors");
        hashMap.put("link", "file:///android_asset/connector.html");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("title","Punctuation");
        hashMap.put("link", "file:///android_asset/Puncuation.html");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("title","Modifiers");
        hashMap.put("link", "file:///android_asset/modifier.html");
        arrayList.add(hashMap);

        hashMap = new HashMap<>();
        hashMap.put("title","Proverb,Idioms and Phrases");
        hashMap.put("link", "file:///android_asset/idioms.html");
        arrayList.add(hashMap);

    }
    private class Adapter extends RecyclerView.Adapter<Adapter.OfflineContentViewHolder>{
        @NonNull
        @Override
        public OfflineContentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            LayoutInflater layoutInflater=LayoutInflater.from(ContentActivity.this);
            // Here, online item layout  is used as offline layout
            View view = layoutInflater.inflate(R.layout.item_online_session,parent,false);
            return new OfflineContentViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull OfflineContentViewHolder holder, int position) {
            hashMap = arrayList.get(position);
            String title=hashMap.get("title");
            String link=hashMap.get("link");

            holder.button.setText(title);

            holder.button.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent=new Intent(ContentActivity.this,Note.class);
                    intent.putExtra("lecturePdf",link);
                    startActivity(intent);
                }
            });
        }

        @Override
        public int getItemCount() {
            return arrayList.size();
        }
        public  class OfflineContentViewHolder extends RecyclerView.ViewHolder{
            Button button;
            public OfflineContentViewHolder(@NonNull View itemView) {
                super(itemView);
                button = itemView.findViewById(R.id.button);
            }
        }
    }
}