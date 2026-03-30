package com.example.englishgrammerplus;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Objects;

public class All_contents_here extends Fragment {
    Button grammar,exam;
    TextView exam_week,university_mcq;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_all_contents_here, container, false);

        grammar = view.findViewById(R.id.grammar);
        exam = view.findViewById(R.id.exam);
        exam_week = view.findViewById(R.id.exam_week);

        university_mcq=view.findViewById(R.id.university_mcq);

        Note.onlineUrl="";

        university_mcq.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    if(isInternetAvailable(requireContext())){
                        startActivity(new Intent(requireActivity(), OnlineSession.class));
                    }else{
                        showAlertDialog();
                    }
                } catch (Exception e) {
                    Toast.makeText(requireContext(), e.getMessage(), Toast.LENGTH_SHORT).show();
                }

            }
        });


        grammar.setOnClickListener(v ->
                startActivity(new Intent(requireActivity(), ContentActivity.class))
        );

        exam.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(requireActivity(), ExamActivityBefore.class));
            }
        });
        exam_week.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (isInternetAvailable(requireContext())) {

                    String rules =
                            "📘 Exam Information\n\n" +

                                    "• Number of Questions: 20\n" +
                                    "• Exam Time: 20 Minutes\n" +
                                    "• Total Marks: 20\n" +
                                    "• Each question carries 1 mark\n" +
                                    "• No negative marking\n" +
                                    "• Do not press back or exit during the exam\n\n" +

                                    "⚠ Important Notice:\n" +
                                    "This exam is intended to be taken sincerely.\n" +
                                    "Please avoid multiple attempts and complete it honestly.\n\n" +

                                    "📘 পরীক্ষার তথ্য\n\n" +

                                    "• প্রশ্ন সংখ্যা: ২০টি\n" +
                                    "• পরীক্ষার সময়: ২০ মিনিট\n" +
                                    "• মোট নম্বর: ২০\n" +
                                    "• প্রতিটি প্রশ্নের মান: ১ নম্বর\n" +
                                    "• নেগেটিভ মার্কিং নেই\n" +
                                    "• পরীক্ষা চলাকালীন Back বা Exit চাপবেন না\n\n" +

                                    "⚠ গুরুত্বপূর্ণ নির্দেশনা:\n" +
                                    "এই পরীক্ষা সততার সাথে দেওয়ার জন্য অনুরোধ করা হচ্ছে।\n" +
                                    "অনুগ্রহ করে একাধিকবার পরীক্ষা দেওয়া থেকে বিরত থাকুন।";


                    TextView title = new TextView(requireContext());
                    title.setText("Exam Instructions");
                    title.setGravity(Gravity.CENTER);
                    title.setPadding(20, 30, 20, 30);
                    title.setTextSize(20);
                    title.setTypeface(null, Typeface.BOLD);

                    AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
                    builder.setCustomTitle(title);
                    builder.setMessage(rules);
                    builder.setCancelable(false);

                    builder.setPositiveButton("Start Exam", (dialog, which) -> {
                        dialog.dismiss();
                        OnlineExam.url = "https://dhakashoping.xyz/dailyquestion.json";
                        Intent intent = new Intent(requireActivity(), OnlineExam.class);
                        startActivity(intent);
                    });

                    builder.setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss());

                    builder.show();

                } else {
                    showAlertDialog();
                }


            }
        });
        return view;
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

    public void showAlertDialog(){
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setTitle("No Internet Connection");
        builder.setMessage("Please check your internet connection and try again.");
        builder.setCancelable(false);

        builder.setPositiveButton("Ok", (dialog, which) -> {
           dialog.dismiss();
        });

        AlertDialog alertDialog = builder.create();
        alertDialog.show();
    }

}
