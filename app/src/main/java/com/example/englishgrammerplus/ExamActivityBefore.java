package com.example.englishgrammerplus;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ExamActivityBefore extends AppCompatActivity {

    TextView preposition_q,verb_q,gerund_q,synonym_q,du_21_22,du_20_21,du_19_20,next_Btn;
    int check=0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exam_before);
        preposition_q = findViewById(R.id.preposition_q);
        verb_q = findViewById(R.id.verb_q);
        gerund_q = findViewById(R.id.gerund_q);
        synonym_q = findViewById(R.id.synonym_q);
        du_21_22 = findViewById(R.id.du_21_22);
        du_20_21 = findViewById(R.id.du_20_21);
        du_19_20 = findViewById(R.id.du_19_20);

        next_Btn = findViewById(R.id.next_Btn);




        preposition_q.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("UseCompatLoadingForDrawables")
            @Override
            public void onClick(View view) {
                ExamActivity.check=1;
                preposition_q.setBackgroundColor(Color.parseColor("#800000"));
                verb_q.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                gerund_q.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                synonym_q.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                du_21_22.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                du_20_21.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                du_19_20.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));

                check=1;
                next_Btn.setText("Continue");

            }
        });
        verb_q.setOnClickListener(new View.OnClickListener() {
            @SuppressLint({"UseCompatLoadingForDrawables", "SetTextI18n"})
            @Override
            public void onClick(View view) {
                ExamActivity.check=2;
                preposition_q.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                verb_q.setBackgroundColor(Color.parseColor("#800000"));
                gerund_q.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                synonym_q.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                du_21_22.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                du_20_21.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                du_19_20.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                check=1;
                next_Btn.setText("Continue");
            }
        });
        gerund_q.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("UseCompatLoadingForDrawables")
            @Override
            public void onClick(View view) {
                ExamActivity.check=3;
                preposition_q.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                verb_q.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                gerund_q.setBackgroundColor(Color.parseColor("#800000"));
                synonym_q.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                du_21_22.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                du_20_21.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                du_19_20.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                check=1;
                next_Btn.setText("Continue");

            }
        });
        synonym_q.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("UseCompatLoadingForDrawables")
            @Override
            public void onClick(View view) {
                ExamActivity.check=4;
                preposition_q.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                verb_q.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                gerund_q.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                synonym_q.setBackgroundColor(Color.parseColor("#800000"));
                du_21_22.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                du_20_21.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                du_19_20.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));

                check=1;
                next_Btn.setText("Continue");
            }
        });
        du_21_22.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("UseCompatLoadingForDrawables")
            @Override
            public void onClick(View view) {
                ExamActivity.check=5;
                preposition_q.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                verb_q.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                gerund_q.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                synonym_q.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                du_21_22.setBackgroundColor(Color.parseColor("#800000"));
                du_20_21.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                du_19_20.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));

                check=1;
                next_Btn.setText("Continue");
            }
        });
        du_20_21.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("UseCompatLoadingForDrawables")
            @Override
            public void onClick(View view) {
                ExamActivity.check=6;
                preposition_q.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                verb_q.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                gerund_q.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                synonym_q.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                du_21_22.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                du_20_21.setBackgroundColor(Color.parseColor("#800000"));
                du_19_20.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));

                check=1;
                next_Btn.setText("Continue");
            }
        });
        du_19_20.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("UseCompatLoadingForDrawables")
            @Override
            public void onClick(View view) {
                ExamActivity.check=7;
                preposition_q.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                verb_q.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                gerund_q.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                synonym_q.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                du_21_22.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                du_20_21.setBackground(getResources().getDrawable(R.drawable.bg_option_ripple));
                du_19_20.setBackgroundColor(Color.parseColor("#800000"));

                check=1;
                next_Btn.setText("Continue");
            }
        });
        next_Btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder builder = new AlertDialog.Builder(ExamActivityBefore.this);
                if(check>0) {
                    builder.setTitle("Selected an Item");
                    builder.setMessage("Are you sure you want to continue?");

                    builder.setPositiveButton("Sure", (dialog, which) -> {
                        startActivity(new Intent(ExamActivityBefore.this,ExamActivity.class));
                    });
                    builder.setNegativeButton("Cancel", (dialog, which) -> {
                        dialog.dismiss();
                    });
                    AlertDialog alertDialog = builder.create();
                    alertDialog.setCancelable(false);
                    alertDialog.show();
                }
                else {
                    builder.setTitle("Attention!");
                    builder.setMessage("Select any Item.Try Again");

                    builder.setPositiveButton("OK", (dialog, which) -> {
                        dialog.dismiss();
                    });
                    AlertDialog alertDialog = builder.create();
                    alertDialog.setCancelable(false);
                    alertDialog.show();
                }
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        next_Btn.setText("Select an Item");
    }
}