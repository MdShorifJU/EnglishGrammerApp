package com.example.englishgrammerplus;

import android.app.DatePickerDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class ExamActivity extends AppCompatActivity {

    ListView listView;
    Question[] questions;
    int[] ans;
    Button submit;
    MyAdapter myAdapter;
    MyAdapter2 myAdapter2;
    boolean x = true;
    public static int check;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exam);

        submit = findViewById(R.id.submit);
        listView = findViewById(R.id.listView);

        loadData();

        myAdapter = new MyAdapter();
        myAdapter2 = new MyAdapter2();
        listView.setAdapter(myAdapter);

        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (x) {
                    calculateScore();
                } else {
                    x = true;
                    startActivity(new Intent(ExamActivity.this,ExamActivity.class));
                    finish();
                }
            }
        });
    }

    private void calculateScore() {
        int score = 0;

        for (int i = 0; i < questions.length; i++) {
            if (ans[i] == questions[i].correctIndex) ++score;
        }

        TextView tv = new TextView(ExamActivity.this);
        tv.setText("Your Score : " + score);
        tv.setTextSize(22);
        tv.setPadding(40, 60, 40, 60);
        tv.setGravity(Gravity.CENTER);

        AlertDialog.Builder builder = new AlertDialog.Builder(ExamActivity.this);
        builder.setView(tv)
                .setCancelable(false)
                .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                        listView.setAdapter(myAdapter2);
                        submit.setText("ReStart");
                        x = false;
                    }
                });

        AlertDialog dialog = builder.create();
        dialog.show();
    }

    public void loadData() {

        // preposition
        if (check == 1) {
            questions = new Question[]{
                    new Question("Don’t lean — the wall:",
                            new String[]{"on", "upon", "with", "against"}, 3),

                    new Question("Tom lives — the street:",
                            new String[]{"in", "down", "on", "into"}, 2),

                    new Question("He is indifferent — his studies:",
                            new String[]{"to", "in", "with", "from"}, 0),

                    new Question("Virtue will prevail — evils one day:",
                            new String[]{"by", "upon", "over", "with"}, 2),

                    new Question("Every mother yearns — her child:",
                            new String[]{"with", "for", "by", "at"}, 1),

                    new Question("We have five fingers — each hand:",
                            new String[]{"on", "at", "for", "with"}, 0),

                    new Question("My voice reverberated — the walls of the castle:",
                            new String[]{"from", "on", "in", "for"}, 0),

                    new Question("Gopalganj is a district — the Dhaka division of Bangladesh:",
                            new String[]{"by", "at", "on", "in"}, 3),

                    new Question("The growth in trade — SAARC countries remains constrained by border issues:",
                            new String[]{"among", "by", "in", "between"}, 0),

                    new Question("The article raised doubts — how effective the new drug really was:",
                            new String[]{"for", "about", "on", "at"}, 1),

                    new Question("The villagers are in favour — fishing but opposed to hunting:",
                            new String[]{"of", "at", "with", "on"}, 0),

                    new Question("The Meghna flows — the Bay of Bengal:",
                            new String[]{"through", "to", "into", "in"}, 2),

                    new Question("Males are inferior — females in emotional maturity:",
                            new String[]{"to", "by", "than", "of"}, 0),

                    new Question("I count — your help:",
                            new String[]{"after", "upon", "on", "with"}, 1),

                    new Question("She argued — me about the marriage:",
                            new String[]{"with", "for", "to", "from"}, 0),

                    new Question("I always tremble — injection:",
                            new String[]{"on", "in", "with", "for"}, 2),

                    new Question("The government gave — the demands of the people:",
                            new String[]{"into", "in", "to", "over"}, 2),

                    new Question("Gopalganj stands — the bank of the Modhumti river:",
                            new String[]{"in", "at", "on", "by"}, 2),

                    new Question("Deforestation is contributing alarmingly — the extinction of wild lives:",
                            new String[]{"for", "at", "by", "to"}, 3),

                    new Question("She argued — me about the marriage:",
                            new String[]{"with", "for", "by", "to"}, 0)
            };
        }

        else if (check == 2) {
            questions = new Question[]{
                    // right form of verb
                    new Question("The poor man said, 'I ----- starve then beg.'",
                            new String[]{"rather", "would", "would rather", "better did"}, 2),

                    new Question("I am used to ------- coffee in the morning now.",
                            new String[]{"drink", "drank", "drunk", "drinking"}, 3),

                    new Question("He gave up ------ cricket when he got married.",
                            new String[]{"of playing", "playing", "to play", "play"}, 1),

                    new Question("If you insist ------, you must pay my fare.",
                            new String[]{"on me to come", "on my coming", "on me coming", "on that I come"}, 1),

                    new Question("The ring that I was looking at is gone, someone else ---- it.",
                            new String[]{"must have bought", "must had bought", "must buy", "must be buying"}, 0),

                    new Question("We are looking forward to ------ soon.",
                            new String[]{"meet you", "meeting you", "have meeting you", "be meeting you"}, 1),

                    new Question("Select the right form of the underlined verb: He appears to try his best.",
                            new String[]{"tried", "tried", "have tried", "trying"}, 3),

                    new Question("I ------ travelling by bus.",
                            new String[]{"am not used to", "did not used to", "used to", "do not use to"}, 0),

                    new Question("She is accustomed to ------ late in the morning.",
                            new String[]{"get up", "getting up", "got up", "had got up"}, 1),

                    new Question("Anis and Rafique ----- the floor.",
                            new String[]{"would clean", "to clean", "cleaned", "clean"}, 3),

                    new Question("The city of Montreal ------ over 70 square miles.",
                            new String[]{"covering", "that covers", "covers", "is covered"}, 2),

                    new Question("The university requires that all its students ----- a course on films.",
                            new String[]{"taking", "take", "took", "had taken"}, 1),

                    new Question("I shall use Google maps in case I (to get) lost in this new city.",
                            new String[]{"will get", "shall get", "would get", "get"}, 3),

                    new Question("You watered your plants yesterday, but later it rained heavily. So you ---- the plants.",
                            new String[]{"did not water", "needed not water", "need not have watered", "none"}, 2),

                    new Question("I would have met you, if you just ------ half an hour earlier.",
                            new String[]{"came", "had come", "had been coming", "will come"}, 1),

                    new Question("I stood so close to her that I could not help ------ what he said to you.",
                            new String[]{"overheard", "overhearted", "to overheard", "overhearing"}, 3),

                    new Question("----- English since I was twelve.",
                            new String[]{"I'm learning", "I've learned", "I learn", "I've learning"}, 1),

                    new Question("The dress and the appearance say that he ----- all his wealth years back.",
                            new String[]{"must lose", "must have lost", "must be lost", "must lost"}, 1),

                    new Question("When Jane came to Britain, she had to get used ----.",
                            new String[]{"driving", "to driving", "to drive", "none"}, 1),

                    new Question("I --- better refuel the car, the petrol tank is almost empty.",
                            new String[]{"were", "do", "had", "are", "have"}, 2)

            };
        }
        else if (check == 3) {
            questions = new Question[]{
                    new Question("I enjoy ------- early on holidays.",
                            new String[]{"getting up", "get up", "to get up", "gotten up"}, 0),

                    new Question("She promised ------- me tomorrow.",
                            new String[]{"calling", "to call", "call", "called"}, 1),

                    new Question("------- the news, she started crying.",
                            new String[]{"Hearing", "To hear", "Heard", "Having hear"}, 0),

                    new Question("He went to the library ------- a book.",
                            new String[]{"borrow", "borrowing", "to borrow", "borrowed"}, 2),

                    new Question("The man ------- by the police was innocent.",
                            new String[]{"arrest", "to arrest", "arrested", "arresting"}, 2),

                    new Question("My father allowed me ------- his car.",
                            new String[]{"drive", "driving", "to drive", "driven"}, 2),

                    new Question("------- on the sofa, he fell asleep.",
                            new String[]{"To lie", "Lying", "Lies", "Lied"}, 1),

                    new Question("She dislikes ------- in public places.",
                            new String[]{"to shout", "shouting", "shouted", "shouts"}, 1),

                    new Question("He went abroad ------- higher studies.",
                            new String[]{"doing", "to do", "for do", "done"}, 1),

                    new Question("------- the work early, they went home.",
                            new String[]{"Completing", "Having completed", "To complete", "Complete"}, 1),

                    new Question("I’m tired of ------- the same thing every day.",
                            new String[]{"do", "doing", "to do", "done"}, 1),

                    new Question("------- the bus, she ran fast.",
                            new String[]{"Catch", "To catch", "Caught", "Catching"}, 3),

                    new Question("She refused ------- his invitation.",
                            new String[]{"accept", "accepting", "to accept", "accepted"}, 2),

                    new Question("The girl ------- by the teacher left the room crying.",
                            new String[]{"scolding", "to scold", "scolded", "scold"}, 2),

                    new Question("He is afraid of ------- alone at night.",
                            new String[]{"staying", "stay", "to stay", "stayed"}, 0),

                    new Question("They decided ------- a new house.",
                            new String[]{"build", "to build", "building", "built"}, 1),

                    new Question("------- the door, he entered the room quietly.",
                            new String[]{"Open", "Opened", "To open", "Having opened"}, 3),

                    new Question("She kept ------- until she succeeded.",
                            new String[]{"trying", "try", "to try", "tried"}, 0),

                    new Question("He apologized for ------- late.",
                            new String[]{"be", "being", "to be", "been"}, 1),

                    new Question("The boy ------- for breaking the vase was crying loudly.",
                            new String[]{"punishing", "to punish", "punished", "punish"}, 2)
            };
        }
        else if (check == 4) {
            questions = new Question[]{
                    // synonym & antonym
                    new Question("Choose the synonym of 'Abundant':",
                            new String[]{"Scarce", "Plentiful", "Rare", "Insufficient"}, 1),

                    new Question("Choose the antonym of 'Generous':",
                            new String[]{"Kind", "Stingy", "Helpful", "Noble"}, 1),

                    new Question("Choose the synonym of 'Diligent':",
                            new String[]{"Lazy", "Hardworking", "Careless", "Slow"}, 1),

                    new Question("Choose the antonym of 'Optimistic':",
                            new String[]{"Hopeful", "Cheerful", "Pessimistic", "Confident"}, 2),

                    new Question("Choose the synonym of 'Eloquent':",
                            new String[]{"Silent", "Fluent", "Awkward", "Mute"}, 1),

                    new Question("Choose the antonym of 'Ancient':",
                            new String[]{"Old", "Modern", "Historic", "Antique"}, 1),

                    new Question("Choose the synonym of 'Hostile':",
                            new String[]{"Friendly", "Aggressive", "Calm", "Peaceful"}, 1),

                    new Question("Choose the antonym of 'Transparent':",
                            new String[]{"Clear", "Opaque", "See-through", "Translucent"}, 1),

                    new Question("Choose the synonym of 'Vivid':",
                            new String[]{"Dull", "Bright", "Faint", "Weak"}, 1),

                    new Question("Choose the antonym of 'Fragile':",
                            new String[]{"Strong", "Weak", "Delicate", "Brittle"}, 0),

                    new Question("Choose the synonym of 'Courageous':",
                            new String[]{"Brave", "Cowardly", "Timid", "Fearful"}, 0),

                    new Question("Choose the antonym of 'Scarce':",
                            new String[]{"Rare", "Abundant", "Limited", "Meager"}, 1),

                    new Question("Choose the synonym of 'Quick':",
                            new String[]{"Slow", "Rapid", "Lazy", "Sluggish"}, 1),

                    new Question("Choose the antonym of 'Expand':",
                            new String[]{"Stretch", "Extend", "Contract", "Increase"}, 2),

                    new Question("Choose the synonym of 'Obedient':",
                            new String[]{"Rebellious", "Compliant", "Disobedient", "Defiant"}, 1),

                    new Question("Choose the antonym of 'Generous':",
                            new String[]{"Selfish", "Charitable", "Kind", "Helpful"}, 0),

                    new Question("Choose the synonym of 'Complicated':",
                            new String[]{"Simple", "Complex", "Easy", "Clear"}, 1),

                    new Question("Choose the antonym of 'Victory':",
                            new String[]{"Success", "Triumph", "Defeat", "Win"}, 2),

                    new Question("Choose the synonym of 'Angry':",
                            new String[]{"Furious", "Calm", "Happy", "Gentle"}, 0),

                    new Question("Choose the antonym of 'Generous':",
                            new String[]{"Kind", "Magnanimous", "Miserly", "Altruistic"}, 2)
            };
        }
        else if (check == 5) {
            questions = new Question[]{
                    new Question("If someone is pessimistic, s/he is not ____.",
                            new String[]{"fantastic", "optimistic", "sarcastic", "tragic"}, 1),

                    new Question("Would you like to go ___ a walk?",
                            new String[]{"to", "in", "for", "out"}, 2),

                    new Question("They could not help ____ leave the car on the road, where it had broken down.",
                            new String[]{"unless", "but", "than", "instead of"}, 1),

                    new Question("There is nothing ____ a glass of cold water on a hot sunny day.",
                            new String[]{"as refreshed as", "more refreshing than", "so refreshing that", "refreshing enough"}, 1),

                    new Question("\"Things really took off when Microsoft Windows was introduced in 1985.\" In this sentence \"took off\" refers to _____.",
                            new String[]{"replacement of older version", "sudden rise in popularity", "rise in competition", "price increase"}, 1),

                    new Question("_____ the rise in unemployment in cities, more and more people continue to move to urban centres.",
                            new String[]{"In addition to", "Despite", "Due to", "Even though"}, 1),

                    new Question("The synonym of \"conspicuous\" is _______.",
                            new String[]{"noticeable", "hidden", "complex", "together"}, 0),

                    new Question("When Rupak entered the class, the lecture _____, so he found it hard to follow.",
                            new String[]{"just began", "had already begun", "had already ended", "was about to end"}, 1),

                    new Question("Our college principal is an academic ______.",
                            new String[]{"through and through", "out and about", "ins and outs", "on and off"}, 0),

                    new Question("During the COVID-19 pandemic, many families had to deal with ____ in order to reduce expenditure.",
                            new String[]{"lucidity", "austerity", "benignity", "garrulity"}, 1),

                    new Question("_____ a taxi, we wouldn't have missed the train.",
                            new String[]{"If we took", "If we had taken", "If we take", "If we will take"}, 1),

                    new Question("They ____ this much fun since they came to study at this school.",
                            new String[]{"do not have", "had not had", "have not had", "had not have"}, 2),

                    new Question("She will be studying science, ____?",
                            new String[]{"isn't she?", "will she not?", "wouldn't she?", "won't she?"}, 3),

                    new Question("Choose the correctly spelled word:",
                            new String[]{"argumant", "weired", "repeatition", "misspell"}, 3),

                    new Question("She is too tired to put ____ this noise anymore.",
                            new String[]{"up with", "up at", "on with", "on to"}, 0)
            };
        }
        else if (check == 6) {
            questions = new Question[]{
                    new Question("____ his alert and vigilant presence, all predatory animals were said to have been kept within bounds.",
                            new String[]{"Hence", "However", "In addition to", "Because of"}, 3),

                    new Question("If I had a car, ______.",
                            new String[]{"I took you to a long drive", "I would have been taken you to a long drive", "I would have taken you to a long drive", "I would take you to a long drive"}, 3),

                    new Question("The organization helps ___ elderly.",
                            new String[]{"the", "an", "a", "no article"}, 3),

                    new Question("Do you get ___ well ___ your sister?",
                            new String[]{"by, to", "on, with", "into, with", "in, to"}, 1),

                    new Question("Don't make so much noise. Shibli ___ to study for his admission test!",
                            new String[]{"try", "tries", "tried", "is trying"}, 3),

                    new Question("Would you mind ___ a cup of coffee with me?",
                            new String[]{"drink", "having to drink", "having", "to drink"}, 2),

                    new Question("Bangladesh is ____ huge inland open water resources.",
                            new String[]{"equipped with", "submerged by", "blessed by", "blessed with"}, 3),

                    new Question("By this time next year, I ___ all my exams.",
                            new String[]{"will taken", "have taken", "will have taken", "took"}, 2),

                    new Question("The synonym of 'incompatible' is:",
                            new String[]{"disqualified", "incomprehensible", "unsuitable", "incompetent"}, 2),

                    new Question("If you are skeptical, you are:",
                            new String[]{"credulous", "villainous", "philosophical", "doubtful"}, 3),

                    new Question("Change the voice of the sentence: 'He does not like people laughing at him'.",
                            new String[]{"People laughing at him are not liked by him", "He does not like being laughed at", "To be laughed at by people are not like by him", "He does not like him being laughed at by People"}, 0),

                    new Question("The noun of 'bore' is:",
                            new String[]{"boring", "bores", "bored", "boredom"}, 3),

                    new Question("Whose book is that?",
                            new String[]{"It's of Mita's", "It's Mitas'", "It's Mita's", "Its Mita's"}, 2),

                    new Question("The antonym of 'malign' is:",
                            new String[]{"hostile", "bad", "benign", "harmful"}, 2),

                    new Question("Choose the correctly spelled word:",
                            new String[]{"Synonymus", "Hippopotamous", "Hypocrisy", "Antonymus"}, 2)
            };
        }
        else if (check == 7) {
            questions = new Question[]{
                    new Question("Which one is the incorrect spelling?",
                            new String[]{"deportation", "depriciation", "denunciation", "denomination"}, 1),

                    new Question("A synonym for ‘compassion’ is —",
                            new String[]{"indifference", "cruelty", "yearning", "heartlessness"}, 2),

                    new Question("As for ___, I prefer to let people make up ___ minds.",
                            new String[]{"myself, each other’s", "me, their own", "my, theirs", "mine, one another"}, 1),

                    new Question("What is the antonym of ‘latent’?",
                            new String[]{"lurking", "hidden", "obvious", "concealed"}, 2),

                    new Question("The noun of ‘excite’ is —",
                            new String[]{"excitable", "exciting", "excited", "excitement"}, 3),

                    new Question("The person who has committed such an ___ crime must be severely punished.",
                            new String[]{"injurious", "unworthy", "uncharitable", "abominable"}, 3),

                    new Question("Monir is sitting ___ the desk ___ front of the door.",
                            new String[]{"at, in", "in, on", "on, on", "at, at"}, 0),

                    new Question("Nutritionists still do not understand the nutritional ___ of jackfruits.",
                            new String[]{"favours", "helps", "goods", "benefits"}, 3),

                    new Question("Kamal found it hard to get up from bed after the alarm clock ___ at six a.m.",
                            new String[]{"sent out", "threw out", "went off", "took out"}, 2),

                    new Question("Sleeplessness causes problems with our ___ clock.",
                            new String[]{"botanical", "biological", "natural", "rhythmical"}, 1)
            };
        }



        ans = new int[questions.length];

        for (int i = 0; i < ans.length; i++) ans[i] = -1;
    }


    private class MyAdapter extends BaseAdapter {

        LayoutInflater layoutInflater;

        MyAdapter() {
            layoutInflater = LayoutInflater.from(ExamActivity.this);
        }

        @Override
        public int getCount() {
            return questions.length;
        }

        @Override
        public Object getItem(int position) {
            return questions[position];
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {

            View view;

            if (convertView == null) {
                view = layoutInflater.inflate(R.layout.item_exam_question, parent, false);
            } else {
                view = convertView;
            }
            TextView question = view.findViewById(R.id.question);
            TextView optionA = view.findViewById(R.id.optionA);
            TextView optionB = view.findViewById(R.id.optionB);
            TextView optionC = view.findViewById(R.id.optionC);
            TextView optionD = view.findViewById(R.id.optionD);

            String[] op = questions[position].options;

            question.setText((position + 1) + ") " + questions[position].q);

            optionA.setText("A. " + op[0]);
            optionB.setText("B. " + op[1]);
            optionC.setText("C. " + op[2]);
            optionD.setText("D. " + op[3]);


            optionA.setBackgroundColor(Color.parseColor("#add8e6"));
            optionB.setBackgroundColor(Color.parseColor("#add8e6"));
            optionC.setBackgroundColor(Color.parseColor("#add8e6"));
            optionD.setBackgroundColor(Color.parseColor("#add8e6"));

            if (ans[position] == 0) optionA.setBackgroundColor(Color.parseColor("#acacac"));
            if (ans[position] == 1) optionB.setBackgroundColor(Color.parseColor("#acacac"));
            if (ans[position] == 2) optionC.setBackgroundColor(Color.parseColor("#acacac"));
            if (ans[position] == 3) optionD.setBackgroundColor(Color.parseColor("#acacac"));

            optionA.setOnClickListener(v -> {
                ans[position] = 0;
                notifyDataSetChanged();
            });

            optionB.setOnClickListener(v -> {
                ans[position] = 1;
                notifyDataSetChanged();
            });

            optionC.setOnClickListener(v -> {
                ans[position] = 2;
                notifyDataSetChanged();
            });

            optionD.setOnClickListener(v -> {
                ans[position] = 3;
                notifyDataSetChanged();
            });

            return view;
        }
    }

    private class MyAdapter2 extends BaseAdapter {

        LayoutInflater layoutInflater;

        MyAdapter2() {
            layoutInflater = LayoutInflater.from(ExamActivity.this);
        }

        @Override
        public int getCount() {
            return questions.length;
        }

        @Override
        public Object getItem(int i) {
            return questions[i];
        }

        @Override
        public long getItemId(int i) {
            return i;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            View view;

            if (convertView == null) {
                view = layoutInflater.inflate(R.layout.item_exam_question, parent, false);
            } else {
                view = convertView;
            }
            TextView question = view.findViewById(R.id.question);
            TextView optionA = view.findViewById(R.id.optionA);
            TextView optionB = view.findViewById(R.id.optionB);
            TextView optionC = view.findViewById(R.id.optionC);
            TextView optionD = view.findViewById(R.id.optionD);

            String[] op = questions[position].options;

            question.setText((position + 1) + ") " + questions[position].q);

            optionA.setText("A. " + op[0]);
            optionB.setText("B. " + op[1]);
            optionC.setText("C. " + op[2]);
            optionD.setText("D. " + op[3]);

            optionA.setBackgroundColor(Color.parseColor("#add8e6"));
            optionB.setBackgroundColor(Color.parseColor("#add8e6"));
            optionC.setBackgroundColor(Color.parseColor("#add8e6"));
            optionD.setBackgroundColor(Color.parseColor("#add8e6"));

            if (questions[position].correctIndex == ans[position]) {
                if (ans[position] == 0) {
                    optionA.setText("✔\uFE0FA. " + op[0]);
                    optionA.setBackgroundColor(Color.parseColor("#33cc5a"));
                } else if (ans[position] == 1) {
                    optionB.setText("✔\uFE0FB. " + op[1]);
                    optionB.setBackgroundColor(Color.parseColor("#33cc5a"));
                } else if (ans[position] == 2) {
                    optionC.setText("✔\uFE0FC. " + op[2]);
                    optionC.setBackgroundColor(Color.parseColor("#33cc5a"));
                } else {
                    optionD.setText("✔\uFE0FD. " + op[3]);
                    optionD.setBackgroundColor(Color.parseColor("#33cc5a"));
                }
            } else if(ans[position]==-1){
                // correct sign
                if (questions[position].correctIndex == 0) {
                    optionA.setBackgroundColor(Color.parseColor("#33cc5a"));
                } else if (questions[position].correctIndex == 1) {
                    optionB.setBackgroundColor(Color.parseColor("#33cc5a"));
                } else if (questions[position].correctIndex == 2) {
                    optionC.setBackgroundColor(Color.parseColor("#33cc5a"));
                } else {
                    optionD.setBackgroundColor(Color.parseColor("#33cc5a"));
                }

            } else if (ans[position]!=-1) {
                //ba160c
                if (ans[position] == 0) {
                    optionA.setBackgroundColor(Color.parseColor("#ba160c"));
                } else if (ans[position] == 1) {
                    optionB.setBackgroundColor(Color.parseColor("#ba160c"));
                } else if (ans[position] == 2) {
                    optionC.setBackgroundColor(Color.parseColor("#ba160c"));
                } else {
                    optionD.setBackgroundColor(Color.parseColor("#ba160c"));
                }

                if (questions[position].correctIndex == 0) {
                    optionA.setBackgroundColor(Color.parseColor("#33cc5a"));
                } else if (questions[position].correctIndex == 1) {
                    optionB.setBackgroundColor(Color.parseColor("#33cc5a"));
                } else if (questions[position].correctIndex == 2) {
                    optionC.setBackgroundColor(Color.parseColor("#33cc5a"));
                } else {
                    optionD.setBackgroundColor(Color.parseColor("#33cc5a"));
                }
            }
            return view;
        }
    }
}
