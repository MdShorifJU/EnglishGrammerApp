package com.example.englishgrammerplus;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.Chronometer;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import org.json.JSONArray;
import org.json.JSONObject;
import java.util.ArrayList;

public class OnlineExam extends AppCompatActivity {

    RecyclerView recycleViewOnlineExam;
    ArrayList<Question> questionList;
    MAdapter adapter;
    NAdapter nAdapter;
    Button submit;
    boolean check=false;
    Chronometer chronometer;
    int[] ans;
    public static String url = "";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_online_exam);

        Window window = getWindow();
        window.setStatusBarColor(ContextCompat.getColor(OnlineExam.this, R.color.main_color2));
        window.setNavigationBarColor(ContextCompat.getColor(OnlineExam.this, R.color.main_color));

        recycleViewOnlineExam = findViewById(R.id.recycleViewOnlineExam);
        submit = findViewById(R.id.submit);
        chronometer = findViewById(R.id.chronometer);


        questionList = new ArrayList<>();
        adapter = new MAdapter();
        nAdapter = new NAdapter();

        recycleViewOnlineExam.setLayoutManager(new LinearLayoutManager(this));
        recycleViewOnlineExam.setAdapter(adapter);

        loadDataWeekly();

        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if(isInternetAvailable(OnlineExam.this)){
                    if(!check){
                        new AlertDialog.Builder(OnlineExam.this)
                                .setTitle("Notice")
                                .setMessage("Do you want to submit your exam?")
                                .setCancelable(false)
                                .setPositiveButton("Yes", (dialog, which) -> {
                                    dialog.dismiss();
                                    calculateScore();
                                })
                                .setNegativeButton("No, Continue", (dialog, which) -> {
                                    dialog.dismiss();
                                })
                                .show();
                    }else {
                        OnlineExam.this.finish();
                    }
                }else {
                    showAlertDialog2();
                }

            }
        });


    }

    // ================= SCORE =================
    @SuppressLint({"SetTextI18n", "NotifyDataSetChanged"})
    public void calculateScore() {

        chronometer.stop();
        check=true;
        submit.setText("Back");

        if (ans == null || questionList.isEmpty()) {
            Toast.makeText(this, "Exam not loaded yet", Toast.LENGTH_SHORT).show();
            return;
        }
        int score = 0;

        for (int i = 0; i < questionList.size(); i++) {
            if (ans[i] == questionList.get(i).correctIndex) {
                score++;
            }
        }

        TextView tv = new TextView(this);
        tv.setText("Your Score : " + score+"/"+questionList.size());
        tv.setTextSize(22);
        tv.setPadding(40, 60, 40, 60);
        tv.setGravity(Gravity.CENTER);

        new AlertDialog.Builder(this)
                .setView(tv)
                .setCancelable(false)
                .setNegativeButton("Back", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        OnlineExam.this.finish();
                    }
                })
                .setPositiveButton("Ok,See Answer", (dialog, which) -> {
                   dialog.dismiss();
                   recycleViewOnlineExam.setAdapter(nAdapter);
                   nAdapter.notifyDataSetChanged();

                }).show();
    }

    // ================= LOAD DATA =================
    private void loadDataWeekly() {

        if (url == null || url.trim().isEmpty()) {
            showServerErrorDialog();
            return;
        }
        RequestQueue queue = Volley.newRequestQueue(this);

        @SuppressLint("NotifyDataSetChanged") JsonArrayRequest request =
                new JsonArrayRequest(Request.Method.GET, url, null,
                        response -> {
                            try {
                                for (int i = 0; i < response.length(); i++) {
                                    JSONObject object = response.getJSONObject(i);

                                    String question = object.getString("question");
                                    JSONArray optionsArray = object.getJSONArray("options");

                                    String[] options = new String[4];
                                    for (int j = 0; j < 4; j++) {
                                        options[j] = optionsArray.getString(j);
                                    }

                                    int correctIndex = object.getInt("correctIndex");
                                    questionList.add(new Question(question, options, correctIndex));
                                }


                                int size = questionList.size();
                                if (size == 0) {
                                    Toast.makeText(this, "No questions found", Toast.LENGTH_LONG).show();
                                    finish();
                                    return;
                                }
                                ans = new int[size];
                                for (int i = 0; i < size; i++) ans[i] = -1;

                                adapter.notifyDataSetChanged();

                                //---------------------------------------------------------
                                long examTimeMillis = size * 60L * 1000L;

                                chronometer.setBase(SystemClock.elapsedRealtime());
                                chronometer.start();

                                chronometer.setOnChronometerTickListener(ch -> {
                                    long elapsedMillis =
                                            SystemClock.elapsedRealtime() - ch.getBase();

                                    if (!check && elapsedMillis >= examTimeMillis) {
                                        ch.stop();
                                        calculateScore();
                                        Toast.makeText(this, "Time Up!", Toast.LENGTH_LONG).show();
                                    }
                                });

                            } catch (Exception e) {
                                Toast.makeText(this, "JSON Error", Toast.LENGTH_SHORT).show();
                            }
                        },
                        new Response.ErrorListener() {
                            @Override
                            public void onErrorResponse(VolleyError volleyError) {
                                if(isInternetAvailable(OnlineExam.this)){
                                   showServerErrorDialog();
                                }else{
                                    showAlertDialog();
                                }
                            }
                        }
                );

        queue.add(request);
    }

    // ================= MAIN ADAPTER =================
    public class MAdapter extends RecyclerView.Adapter<MAdapter.AllViewHolder2> {

        @NonNull
        @Override
        public AllViewHolder2 onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_online, parent, false);
            return new AllViewHolder2(view);
        }

        @Override
        public void onBindViewHolder(@NonNull AllViewHolder2 holder, int position) {

            Question q = questionList.get(position);

            holder.question.setText(position + 1 + ") " + q.q);
            holder.option1.setText("1. " + q.options[0]);
            holder.option2.setText("2. " + q.options[1]);
            holder.option3.setText("3. " + q.options[2]);
            holder.option4.setText("4. " + q.options[3]);

            holder.option1.setBackgroundColor(Color.parseColor("#4A4E6A"));
            holder.option2.setBackgroundColor(Color.parseColor("#4A4E6A"));
            holder.option3.setBackgroundColor(Color.parseColor("#4A4E6A"));
            holder.option4.setBackgroundColor(Color.parseColor("#4A4E6A"));

            if (ans[position] == 0)
                holder.option1.setBackgroundColor(Color.parseColor("#5b39c6"));
            else if (ans[position] == 1)
                holder.option2.setBackgroundColor(Color.parseColor("#5b39c6"));
            else if (ans[position] == 2)
                holder.option3.setBackgroundColor(Color.parseColor("#5b39c6"));
            else if (ans[position] == 3)
                holder.option4.setBackgroundColor(Color.parseColor("#5b39c6"));

            holder.option1.setOnClickListener(v -> {
                ans[position] = 0;
                notifyItemChanged(position);
            });

            holder.option2.setOnClickListener(v -> {
                ans[position] = 1;
                notifyItemChanged(position);
            });

            holder.option3.setOnClickListener(v -> {
                ans[position] = 2;
                notifyItemChanged(position);
            });

            holder.option4.setOnClickListener(v -> {
                ans[position] = 3;
                notifyItemChanged(position);
            });
        }

        @Override
        public int getItemCount() {
            return questionList.size();
        }

        class AllViewHolder2 extends RecyclerView.ViewHolder {
            TextView question, option1, option2, option3, option4;

            AllViewHolder2(@NonNull View itemView) {
                super(itemView);
                question = itemView.findViewById(R.id.question);
                option1 = itemView.findViewById(R.id.option1);
                option2 = itemView.findViewById(R.id.option2);
                option3 = itemView.findViewById(R.id.option3);
                option4 = itemView.findViewById(R.id.option4);
            }
        }
    }

    // ================= RESULT ADAPTER =================
    class NAdapter extends RecyclerView.Adapter<NAdapter.AllViewHolder2> {

        @NonNull
        @Override
        public AllViewHolder2 onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_online, parent, false);
            return new AllViewHolder2(view);
        }
        @Override
        public void onBindViewHolder(@NonNull AllViewHolder2 holder, int position) {

            Question q = questionList.get(position);

            holder.question.setText((position + 1) + ") " + q.q);

            // Reset all option backgrounds and text
            holder.option1.setBackgroundColor(Color.parseColor("#4A4E6A"));
            holder.option2.setBackgroundColor(Color.parseColor("#4A4E6A"));
            holder.option3.setBackgroundColor(Color.parseColor("#4A4E6A"));
            holder.option4.setBackgroundColor(Color.parseColor("#4A4E6A"));

            holder.option1.setText("1. " + q.options[0]);
            holder.option2.setText("2. " + q.options[1]);
            holder.option3.setText("3. " + q.options[2]);
            holder.option4.setText("4. " + q.options[3]);

            // Unanswered
            if (ans[position] == -1) {
                switch (q.correctIndex) {
                    case 0:
                        holder.option1.setText("✔ 1. " + q.options[0]);
                        break;
                    case 1:
                        holder.option2.setText("✔ 2. " + q.options[1]);
                        break;
                    case 2:
                        holder.option3.setText("✔ 3. " + q.options[2]);
                        break;
                    case 3:
                        holder.option4.setText("✔ 4. " + q.options[3]);
                        break;
                }
            }
            // Answered
            else if (ans[position] == q.correctIndex){
                // Correct answer always gets ✔ + background
                switch (q.correctIndex) {
                    case 0:
                        holder.option1.setText("✔ 1. " + q.options[0]);
                        holder.option1.setBackgroundColor(Color.parseColor("#5b39c6"));
                        break;
                    case 1:
                        holder.option2.setText("✔ 2. " + q.options[1]);
                        holder.option2.setBackgroundColor(Color.parseColor("#5b39c6"));
                        break;
                    case 2:
                        holder.option3.setText("✔ 3. " + q.options[2]);
                        holder.option3.setBackgroundColor(Color.parseColor("#5b39c6"));
                        break;
                    case 3:
                        holder.option4.setText("✔ 4. " + q.options[3]);
                        holder.option4.setBackgroundColor(Color.parseColor("#5b39c6"));
                        break;
                }
            }
                else if (ans[position] != q.correctIndex) {
                    switch (ans[position]) {
                        case 0:
                            holder.option1.setText("❌ 1. " + q.options[0]);
                            holder.option1.setBackgroundColor(Color.parseColor("#5b39c6"));
                            break;
                        case 1:
                            holder.option2.setText("❌ 2. " + q.options[1]);
                            holder.option2.setBackgroundColor(Color.parseColor("#5b39c6"));
                            break;
                        case 2:
                            holder.option3.setText("❌ 3. " + q.options[2]);
                            holder.option3.setBackgroundColor(Color.parseColor("#5b39c6"));
                            break;
                        case 3:
                            holder.option4.setText("❌ 4. " + q.options[3]);
                            holder.option4.setBackgroundColor(Color.parseColor("#5b39c6"));
                            break;
                    }

                switch (q.correctIndex) {
                    case 0:
                        holder.option1.setText("✔ 1. " + q.options[0]);
                        break;
                    case 1:
                        holder.option2.setText("✔ 2. " + q.options[1]);
                        break;
                    case 2:
                        holder.option3.setText("✔ 3. " + q.options[2]);
                        break;
                    case 3:
                        holder.option4.setText("✔ 4. " + q.options[3]);
                        break;
                }
            }
        }


        @Override
        public int getItemCount() {
            return questionList.size();
        }

        class AllViewHolder2 extends RecyclerView.ViewHolder {
            TextView question, option1, option2, option3, option4;

            AllViewHolder2(@NonNull View itemView) {
                super(itemView);
                question = itemView.findViewById(R.id.question);
                option1 = itemView.findViewById(R.id.option1);
                option2 = itemView.findViewById(R.id.option2);
                option3 = itemView.findViewById(R.id.option3);
                option4 = itemView.findViewById(R.id.option4);
            }
        }
    }

    public boolean isInternetAvailable(Context context) {
        ConnectivityManager cm =
                (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);

        if (cm == null) return false;

        Network network = cm.getActiveNetwork();
        if (network == null) return false;

        NetworkCapabilities capabilities = cm.getNetworkCapabilities(network);
        if (capabilities == null) return false;

        return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
                && capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED);
    }
    private void showServerErrorDialog() {

        String message =
                "⚠ Server Loading Problem\n\n" +
                        "Sorry for the inconvenience.\n" +
                        "We are unable to load the exam right now.\n" +
                        "Please try again after some time.\n\n" +

                        "⚠ সার্ভার লোডিং সমস্যা\n\n" +
                        "দুঃখিত, এই মুহূর্তে সার্ভার থেকে ডাটা লোড করা যাচ্ছে না।\n" +
                        "অনুগ্রহ করে কিছু সময় পরে আবার চেষ্টা করুন।";

        TextView title = new TextView(OnlineExam.this);
        title.setText("Server Error");
        title.setGravity(Gravity.CENTER);
        title.setPadding(20, 30, 20, 30);
        title.setTextSize(20);
        title.setTypeface(null, Typeface.BOLD);

        AlertDialog.Builder builder = new AlertDialog.Builder(OnlineExam.this);
        builder.setCustomTitle(title);
        builder.setMessage(message);
        builder.setCancelable(false);

        builder.setPositiveButton("BACK", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                OnlineExam.this.finish();
            }
        });

        builder.show();
    }

    public void showAlertDialog(){
        AlertDialog.Builder builder = new AlertDialog.Builder(OnlineExam.this);
        builder.setTitle("No Internet Connection");
        builder.setMessage("Please check your internet connection and try again.");
        builder.setCancelable(false);

        builder.setPositiveButton("back", (dialog, which) -> {
            dialog.dismiss();
            OnlineExam.this.finish();
        });

        AlertDialog alertDialog = builder.create();
        alertDialog.show();
    }

    public void showAlertDialog2(){
        AlertDialog.Builder builder = new AlertDialog.Builder(OnlineExam.this);
        builder.setTitle("No Internet Connection");
        builder.setMessage("Please check your internet connection and try again.");
        builder.setCancelable(false);

        builder.setPositiveButton("Ok", (dialog, which) -> {
            dialog.dismiss();
        });

        AlertDialog alertDialog = builder.create();
        alertDialog.show();
    }


    @SuppressLint("GestureBackNavigation")
    @Override
    public void onBackPressed() {

        if(check)
            super.onBackPressed();
        else{
            new AlertDialog.Builder(this)
                    .setTitle("Notice")
                    .setMessage("Do you want to submit your exam?")
                    .setCancelable(false)
                    .setPositiveButton("Yes", (dialog, which) -> {
                        dialog.dismiss();
                        calculateScore();
                    })
                    .setNegativeButton("No, Continue", (dialog, which) -> {
                        dialog.dismiss();
                    })
                    .show();
        }

    }
}
