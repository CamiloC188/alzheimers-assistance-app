package com.example.memblu11;

import androidx.appcompat.app.AppCompatActivity;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.VideoView;
import java.util.Random;
import static android.view.View.VISIBLE;
import static java.lang.Integer.parseInt;

public class EncontrarImagenJuego extends AppCompatActivity {
    SharedPreferences sp;
    private Canvas canvas;
    private View decorView;

    ObjectAnimator red, blue, green,orange, brightobject;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.encontrar_imagen);

        //to save data (in the form of string) that needs to be used in the future onto the phone
        sp = getSharedPreferences("MyUserPrefs", Context.MODE_PRIVATE);
        //on start default settings
        SharedPreferences.Editor editor = sp.edit();


        //these are the arrow keys that one needs to press
        ImageView bred = (ImageView) findViewById(R.id.red);
        ImageView bblue = (ImageView) findViewById(R.id.blue);
        ImageView bgreen = (ImageView) findViewById(R.id.green);
        ImageView borange = (ImageView) findViewById(R.id.orange);

        bred.setAlpha(0.9f);
        bblue.setAlpha(0.9f);
        bgreen.setAlpha(0.9f);
        borange.setAlpha(0.9f);

        ImageView finalcharacter = (ImageView) findViewById(R.id.finalcharacter);
        ImageView bright = (ImageView) findViewById(R.id.bright);
        ImageView bright2 = (ImageView) findViewById(R.id.bright2);
        ImageView bright3 = (ImageView) findViewById(R.id.bright3);
        ImageView bright4 = (ImageView) findViewById(R.id.bright4);

        ImageView imageViewBack = findViewById(R.id.imageView7);
        imageViewBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Termina la actividad actual y regresa a la anterior
            }
        });

        ImageView yourturn = (ImageView) findViewById(R.id.yourturn);


        //level status
        TextView level = (TextView) findViewById(R.id.level);

        editor.putString("level", "1");
        editor.apply();

        editor.putString("memorylevel", "1");
        editor.apply();

        editor.putString("textinput", "");
        editor.apply();

        editor.putString("lockpressing", "");
        editor.apply();


        String memoryscore = sp.getString("memoryscore", "1");
        level.setText("Nivel: " + "1" + " - " + "Puntuación: " + memoryscore);

        //hide status bar (for full screen purposes)
        decorView = getWindow().getDecorView();
        decorView.setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() {
            @Override
            public void onSystemUiVisibilityChange(int visibility) {
                if (visibility == 0)
                    decorView.setSystemUiVisibility(hideSystemBars());
            }
        });


        //random number generator for the sequence of arrow keys that are required to be pressed
        int min = 1;
        int max = 4;
        int random1 = new Random().nextInt((max - min) + 1) + min;
        int random2 = new Random().nextInt((max - min) + 1) + min;
        int random3 = new Random().nextInt((max - min) + 1) + min;
        int random4 = new Random().nextInt((max - min) + 1) + min;
        int random5 = new Random().nextInt((max - min) + 1) + min;
        int random6 = new Random().nextInt((max - min) + 1) + min;
        int random7 = new Random().nextInt((max - min) + 1) + min;
        int random8 = new Random().nextInt((max - min) + 1) + min;
        int random9 = new Random().nextInt((max - min) + 1) + min;
        int random10 = new Random().nextInt((max - min) + 1) + min;
        int random11 = new Random().nextInt((max - min) + 1) + min;
        int random12 = new Random().nextInt((max - min) + 1) + min;


        //conversion to string because SharedPreferences only saves the data in the string format
        String randomm1 = new Integer(random1).toString();
        String randomm2 = new Integer(random2).toString();
        String randomm3 = new Integer(random3).toString();
        String randomm4 = new Integer(random4).toString();
        String randomm5 = new Integer(random1).toString();
        String randomm6 = new Integer(random2).toString();
        String randomm7 = new Integer(random3).toString();
        String randomm8 = new Integer(random4).toString();
        String randomm9 = new Integer(random1).toString();
        String randomm10 = new Integer(random2).toString();
        String randomm11 = new Integer(random3).toString();
        String randomm12 = new Integer(random4).toString();
        //

        //putting the strings into the respective SharedPreferences such as beat1-1
        editor.putString("beat1-1", randomm1);
        editor.apply();
        editor.putString("beat1-2", randomm2);
        editor.apply();
        editor.putString("beat1-3", randomm3);
        editor.apply();
        editor.putString("beat1-4", randomm4);
        editor.apply();
        editor.putString("beat1-5", randomm5);
        editor.apply();
        editor.putString("beat1-6", randomm6);
        editor.apply();
        editor.putString("beat1-7", randomm7);
        editor.apply();
        editor.putString("beat1-8", randomm8);
        editor.apply();
        editor.putString("beat1-9", randomm9);
        editor.apply();
        editor.putString("beat1-10", randomm10);
        editor.apply();
        editor.putString("beat1-11", randomm11);
        editor.apply();
        editor.putString("beat1-12", randomm12);
        editor.apply();

        String lockpressingcheck = "";
        if (!lockpressingcheck.equals("1")) {
            editor.putString("lockpressing", "1");
            editor.apply();

            final Handler handlerstart1 = new Handler();
            handlerstart1.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms

                    beatdisplay1();
                }
            }, 3000);
            final Handler handleryourturn1 = new Handler();
            handleryourturn1.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    yourturn.setVisibility(VISIBLE);
                }
            }, 4000);
            final Handler handleryourturn2 = new Handler();
            handleryourturn2.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    yourturn.setVisibility(View.INVISIBLE);
                    editor.putString("lockpressing", "");
                    editor.apply();
                }
            }, 5000);
        }

        //when the left arrow key button is pressed, it executes the following instructions
        bred.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String lockpressingcheck = sp.getString("lockpressing", "");
                if (!lockpressingcheck.equals("1")) {
                    bright.setVisibility(VISIBLE);
                    brightobject = brightobject.ofFloat(bright, "alpha", 0, 0.75f);
                    brightobject.setDuration(150);
                    brightobject.start();
                    final Handler handler = new Handler();
                    handler.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            // Do something after 5s = 5000ms
                            brightobject = brightobject.ofFloat(bright, "alpha", 0.75f, 0);
                            brightobject.setDuration(150);
                            brightobject.start();
                        }
                    }, 150);
                    //get full beats pattern
                    String beat101 = sp.getString("beat1-1", "0");
                    String beat102 = sp.getString("beat1-2", "0");
                    String beat103 = sp.getString("beat1-3", "0");
                    String beat104 = sp.getString("beat1-4", "0");
                    String beat105 = sp.getString("beat1-5", "0");
                    String beat106 = sp.getString("beat1-6", "0");
                    String beat107 = sp.getString("beat1-7", "0");
                    String beat108 = sp.getString("beat1-8", "0");
                    String beat109 = sp.getString("beat1-9", "0");
                    String beat110 = sp.getString("beat1-10", "0");
                    String beat111 = sp.getString("beat1-11", "0");
                    String beat112 = sp.getString("beat1-12", "0");
                    String beatlevel1 = beat101;
                    String beatlevel2 = beat101 + beat102;
                    String beatlevel3 = beat101 + beat102 + beat103;
                    String beatlevel4 = beat101 + beat102 + beat103 + beat104;
                    String beatlevel5 = beat101 + beat102 + beat103 + beat104 + beat105;
                    String beatlevel6 = beat101 + beat102 + beat103 + beat104 + beat105 + beat106;
                    String beatlevel7 = beat101 + beat102 + beat103 + beat104 + beat105 + beat106 + beat107;
                    String beatlevel8 = beat101 + beat102 + beat103 + beat104 + beat105 + beat106 + beat107 + beat108;
                    String beatlevel9 = beat101 + beat102 + beat103 + beat104 + beat105 + beat106 + beat107 + beat108 + beat109;
                    String beatlevel10 = beat101 + beat102 + beat103 + beat104 + beat105 + beat106 + beat107 + beat108 + beat109
                            + beat110;
                    String beatlevel11 = beat101 + beat102 + beat103 + beat104 + beat105 + beat106 + beat107 + beat108 + beat109
                            + beat110
                            + beat111;
                    String beatlevel12 = beat101 + beat102 + beat103 + beat104 + beat105 + beat106 + beat107 + beat108 + beat109
                            + beat110
                            + beat111
                            + beat112;
                    String memorylevel = sp.getString("memorylevel", "1");
                    String textinput = sp.getString("textinput", "");
                    String textinputsecondary = textinput + "1";
                    SharedPreferences.Editor editor = sp.edit();
                    editor.putString("textinput", textinputsecondary);
                    editor.apply();
                    if (!textinputsecondary.equals(beatlevel1) &&
                            !textinputsecondary.equals(beatlevel2) &&
                            !textinputsecondary.equals(beatlevel3) &&
                            !textinputsecondary.equals(beatlevel4) &&
                            !textinputsecondary.equals(beatlevel5) &&
                            !textinputsecondary.equals(beatlevel6) &&
                            !textinputsecondary.equals(beatlevel7) &&
                            !textinputsecondary.equals(beatlevel8) &&
                            !textinputsecondary.equals(beatlevel9) &&
                            !textinputsecondary.equals(beatlevel10) &&
                            !textinputsecondary.equals(beatlevel11) &&
                            !textinputsecondary.equals(beatlevel12)
                    ) {
                        gameover();
                    }
                    //level1
                    if (memorylevel.equals("1") && textinputsecondary.equals(beatlevel1)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();
                        editor.putString("memorylevel", "2");
                        editor.apply();
                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();
                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay2();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 5000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 6000);
                    }
                    //level2
                    if (memorylevel.equals("2") && textinputsecondary.equals(beatlevel2)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();
                        editor.putString("memorylevel", "3");
                        editor.apply();
                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();
                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay3();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 6000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 7000);
                    }
                    //level3
                    if (memorylevel.equals("3") && textinputsecondary.equals(beatlevel3)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "4");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay4();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 7000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 8000);

                    }


//level4
                    if (memorylevel.equals("4") && textinputsecondary.equals(beatlevel4)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "5");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay5();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 8000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 9000);
                    }


//level5
                    if (memorylevel.equals("5") && textinputsecondary.equals(beatlevel5)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "6");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay6();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 9000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 10000);

                    }


                    //level6
                    if (memorylevel.equals("6") && textinputsecondary.equals(beatlevel6)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "7");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay7();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 10000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 11000);

                    }


                    //level7
                    if (memorylevel.equals("7") && textinputsecondary.equals(beatlevel7)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "8");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay8();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 11000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 12000);

                    }

                    //level8
                    if (memorylevel.equals("8") && textinputsecondary.equals(beatlevel8)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "9");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay9();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 12000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 13000);

                    }


                    //level9
                    if (memorylevel.equals("9") && textinputsecondary.equals(beatlevel9)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "10");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay10();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 13000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 14000);

                    }


                    //level10
                    if (memorylevel.equals("10") && textinputsecondary.equals(beatlevel10)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "11");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay11();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 14000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 15000);


                    }

//level11
                    if (memorylevel.equals("11") && textinputsecondary.equals(beatlevel11)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "12");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay12();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 15000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 16000);


                    }


                    //level12
                    if (memorylevel.equals("12") && textinputsecondary.equals(beatlevel12)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();
                        finalcharacter.setVisibility(VISIBLE);

                    }

                }


            }
        });



        //blue
        //when the left arrow key button is pressed, it executes the following instructions
        bblue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String lockpressingcheck = sp.getString("lockpressing", "");
                if (!lockpressingcheck.equals("1")) {
                    bright2.setVisibility(VISIBLE);
                    brightobject = brightobject.ofFloat(bright2, "alpha", 0, 0.75f);
                    brightobject.setDuration(150);
                    brightobject.start();
                    final Handler handler = new Handler();
                    handler.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            // Do something after 5s = 5000ms
                            brightobject = brightobject.ofFloat(bright2, "alpha", 0.75f, 0);
                            brightobject.setDuration(150);
                            brightobject.start();
                        }
                    }, 150);


                    //get full beats pattern
                    String beat101 = sp.getString("beat1-1", "0");
                    String beat102 = sp.getString("beat1-2", "0");
                    String beat103 = sp.getString("beat1-3", "0");
                    String beat104 = sp.getString("beat1-4", "0");
                    String beat105 = sp.getString("beat1-5", "0");
                    String beat106 = sp.getString("beat1-6", "0");
                    String beat107 = sp.getString("beat1-7", "0");
                    String beat108 = sp.getString("beat1-8", "0");
                    String beat109 = sp.getString("beat1-9", "0");
                    String beat110 = sp.getString("beat1-10", "0");
                    String beat111 = sp.getString("beat1-11", "0");
                    String beat112 = sp.getString("beat1-12", "0");

                    String beatlevel1 = beat101;
                    String beatlevel2 = beat101 + beat102;
                    String beatlevel3 = beat101 + beat102 + beat103;
                    String beatlevel4 = beat101 + beat102 + beat103 + beat104;
                    String beatlevel5 = beat101 + beat102 + beat103 + beat104 + beat105;
                    String beatlevel6 = beat101 + beat102 + beat103 + beat104 + beat105 + beat106;
                    String beatlevel7 = beat101 + beat102 + beat103 + beat104 + beat105 + beat106 + beat107;
                    String beatlevel8 = beat101 + beat102 + beat103 + beat104 + beat105 + beat106 + beat107 + beat108;
                    String beatlevel9 = beat101 + beat102 + beat103 + beat104 + beat105 + beat106 + beat107 + beat108 + beat109;
                    String beatlevel10 = beat101 + beat102 + beat103 + beat104 + beat105 + beat106 + beat107 + beat108 + beat109
                            + beat110;
                    String beatlevel11 = beat101 + beat102 + beat103 + beat104 + beat105 + beat106 + beat107 + beat108 + beat109
                            + beat110
                            + beat111;
                    String beatlevel12 = beat101 + beat102 + beat103 + beat104 + beat105 + beat106 + beat107 + beat108 + beat109
                            + beat110
                            + beat111
                            + beat112;

                    //

                    String memorylevel = sp.getString("memorylevel", "1");


                    String textinput = sp.getString("textinput", "");
                    String textinputsecondary = textinput + "2";

                    SharedPreferences.Editor editor = sp.edit();
                    editor.putString("textinput", textinputsecondary);
                    editor.apply();

                    if (!textinputsecondary.equals(beatlevel1) &&
                            !textinputsecondary.equals(beatlevel2) &&
                            !textinputsecondary.equals(beatlevel3) &&
                            !textinputsecondary.equals(beatlevel4) &&
                            !textinputsecondary.equals(beatlevel5) &&
                            !textinputsecondary.equals(beatlevel6) &&
                            !textinputsecondary.equals(beatlevel7) &&
                            !textinputsecondary.equals(beatlevel8) &&
                            !textinputsecondary.equals(beatlevel9) &&
                            !textinputsecondary.equals(beatlevel10) &&
                            !textinputsecondary.equals(beatlevel11) &&
                            !textinputsecondary.equals(beatlevel12)
                    ) {
                        gameover();
                    }

                    //level1
                    if (memorylevel.equals("1") && textinputsecondary.equals(beatlevel1)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "2");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);

                        sequencedisplay2();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 5000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 6000);

                    }


                    //level2
                    if (memorylevel.equals("2") && textinputsecondary.equals(beatlevel2)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "3");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay3();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 6000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 7000);

                    }


                    //level3
                    if (memorylevel.equals("3") && textinputsecondary.equals(beatlevel3)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "4");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay4();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 7000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 8000);

                    }

//level4
                    if (memorylevel.equals("4") && textinputsecondary.equals(beatlevel4)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "5");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay5();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 8000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 9000);
                    }


//level5
                    if (memorylevel.equals("5") && textinputsecondary.equals(beatlevel5)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "6");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay6();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 9000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 10000);
                    }

                    //level6
                    if (memorylevel.equals("6") && textinputsecondary.equals(beatlevel6)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "7");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay7();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 10000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 11000);

                    }


                    //level7
                    if (memorylevel.equals("7") && textinputsecondary.equals(beatlevel7)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "8");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay8();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 11000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 12000);

                    }


                    //level8
                    if (memorylevel.equals("8") && textinputsecondary.equals(beatlevel8)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "9");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay9();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 12000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 13000);

                    }


                    //level9
                    if (memorylevel.equals("9") && textinputsecondary.equals(beatlevel9)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "10");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay10();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 13000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 14000);

                    }


                    //level10
                    if (memorylevel.equals("10") && textinputsecondary.equals(beatlevel10)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "11");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay11();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 14000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 15000);


                    }


//level11
                    if (memorylevel.equals("11") && textinputsecondary.equals(beatlevel11)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "12");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay12();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 15000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 16000);


                    }


                    //level12
                    if (memorylevel.equals("12") && textinputsecondary.equals(beatlevel12)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        finalcharacter.setVisibility(VISIBLE);

                    }
                }

            }
        });

        //green
        //when the left arrow key button is pressed, it executes the following instructions
        bgreen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String lockpressingcheck = sp.getString("lockpressing", "");
                if (!lockpressingcheck.equals("1")) {


                    bright3.setVisibility(VISIBLE);
                    brightobject = brightobject.ofFloat(bright3, "alpha", 0, 0.75f);
                    brightobject.setDuration(150);
                    brightobject.start();
                    final Handler handler = new Handler();
                    handler.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            // Do something after 5s = 5000ms
                            brightobject = brightobject.ofFloat(bright3, "alpha", 0.75f, 0);
                            brightobject.setDuration(150);
                            brightobject.start();
                        }
                    }, 150);


                    //get full beats pattern
                    String beat101 = sp.getString("beat1-1", "0");
                    String beat102 = sp.getString("beat1-2", "0");
                    String beat103 = sp.getString("beat1-3", "0");
                    String beat104 = sp.getString("beat1-4", "0");
                    String beat105 = sp.getString("beat1-5", "0");
                    String beat106 = sp.getString("beat1-6", "0");
                    String beat107 = sp.getString("beat1-7", "0");
                    String beat108 = sp.getString("beat1-8", "0");
                    String beat109 = sp.getString("beat1-9", "0");
                    String beat110 = sp.getString("beat1-10", "0");
                    String beat111 = sp.getString("beat1-11", "0");
                    String beat112 = sp.getString("beat1-12", "0");

                    String beatlevel1 = beat101;
                    String beatlevel2 = beat101 + beat102;
                    String beatlevel3 = beat101 + beat102 + beat103;
                    String beatlevel4 = beat101 + beat102 + beat103 + beat104;
                    String beatlevel5 = beat101 + beat102 + beat103 + beat104 + beat105;
                    String beatlevel6 = beat101 + beat102 + beat103 + beat104 + beat105 + beat106;
                    String beatlevel7 = beat101 + beat102 + beat103 + beat104 + beat105 + beat106 + beat107;
                    String beatlevel8 = beat101 + beat102 + beat103 + beat104 + beat105 + beat106 + beat107 + beat108;
                    String beatlevel9 = beat101 + beat102 + beat103 + beat104 + beat105 + beat106 + beat107 + beat108 + beat109;
                    String beatlevel10 = beat101 + beat102 + beat103 + beat104 + beat105 + beat106 + beat107 + beat108 + beat109
                            + beat110;
                    String beatlevel11 = beat101 + beat102 + beat103 + beat104 + beat105 + beat106 + beat107 + beat108 + beat109
                            + beat110
                            + beat111;
                    String beatlevel12 = beat101 + beat102 + beat103 + beat104 + beat105 + beat106 + beat107 + beat108 + beat109
                            + beat110
                            + beat111
                            + beat112;

                    //

                    String memorylevel = sp.getString("memorylevel", "1");


                    String textinput = sp.getString("textinput", "");
                    String textinputsecondary = textinput + "3";

                    SharedPreferences.Editor editor = sp.edit();
                    editor.putString("textinput", textinputsecondary);
                    editor.apply();

                    if (!textinputsecondary.equals(beatlevel1) &&
                            !textinputsecondary.equals(beatlevel2) &&
                            !textinputsecondary.equals(beatlevel3) &&
                            !textinputsecondary.equals(beatlevel4) &&
                            !textinputsecondary.equals(beatlevel5) &&
                            !textinputsecondary.equals(beatlevel6) &&
                            !textinputsecondary.equals(beatlevel7) &&
                            !textinputsecondary.equals(beatlevel8) &&
                            !textinputsecondary.equals(beatlevel9) &&
                            !textinputsecondary.equals(beatlevel10) &&
                            !textinputsecondary.equals(beatlevel11) &&
                            !textinputsecondary.equals(beatlevel12)
                    ) {
                        gameover();
                    }


                    //level1
                    if (memorylevel.equals("1") && textinputsecondary.equals(beatlevel1)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "2");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);

                        sequencedisplay2();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 5000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 6000);


                    }


                    //level2
                    if (memorylevel.equals("2") && textinputsecondary.equals(beatlevel2)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "3");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay3();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 6000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 7000);

                    }


                    //level3
                    if (memorylevel.equals("3") && textinputsecondary.equals(beatlevel3)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "4");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay4();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 7000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 8000);

                    }


//level4
                    if (memorylevel.equals("4") && textinputsecondary.equals(beatlevel4)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "5");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay5();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 8000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 9000);

                    }


//level5
                    if (memorylevel.equals("5") && textinputsecondary.equals(beatlevel5)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "6");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay6();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 9000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 10000);

                    }


                    //level6
                    if (memorylevel.equals("6") && textinputsecondary.equals(beatlevel6)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "7");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay7();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 10000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 11000);

                    }


                    //level7
                    if (memorylevel.equals("7") && textinputsecondary.equals(beatlevel7)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "8");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay8();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 11000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 12000);

                    }


                    //level8
                    if (memorylevel.equals("8") && textinputsecondary.equals(beatlevel8)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "9");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay9();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 12000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 13000);
                    }


                    //level9
                    if (memorylevel.equals("9") && textinputsecondary.equals(beatlevel9)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "10");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay10();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 13000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 14000);
                    }


                    //level10
                    if (memorylevel.equals("10") && textinputsecondary.equals(beatlevel10)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "11");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay11();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 14000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 15000);


                    }


//level11
                    if (memorylevel.equals("11") && textinputsecondary.equals(beatlevel11)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "12");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay12();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 15000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 16000);


                    }


                    //level12
                    if (memorylevel.equals("12") && textinputsecondary.equals(beatlevel12)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        finalcharacter.setVisibility(VISIBLE);

                    }
                }

            }
        });

        //orange
        //when the left arrow key button is pressed, it executes the following instructions
        borange.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String lockpressingcheck = sp.getString("lockpressing", "");
                if (!lockpressingcheck.equals("1")) {


                    bright4.setVisibility(VISIBLE);
                    brightobject = brightobject.ofFloat(bright4, "alpha", 0, 0.75f);
                    brightobject.setDuration(150);
                    brightobject.start();
                    final Handler handler = new Handler();
                    handler.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            // Do something after 5s = 5000ms
                            brightobject = brightobject.ofFloat(bright4, "alpha", 0.75f, 0);
                            brightobject.setDuration(150);
                            brightobject.start();
                        }
                    }, 150);


                    //get full beats pattern
                    String beat101 = sp.getString("beat1-1", "0");
                    String beat102 = sp.getString("beat1-2", "0");
                    String beat103 = sp.getString("beat1-3", "0");
                    String beat104 = sp.getString("beat1-4", "0");
                    String beat105 = sp.getString("beat1-5", "0");
                    String beat106 = sp.getString("beat1-6", "0");
                    String beat107 = sp.getString("beat1-7", "0");
                    String beat108 = sp.getString("beat1-8", "0");
                    String beat109 = sp.getString("beat1-9", "0");
                    String beat110 = sp.getString("beat1-10", "0");
                    String beat111 = sp.getString("beat1-11", "0");
                    String beat112 = sp.getString("beat1-12", "0");

                    String beatlevel1 = beat101;
                    String beatlevel2 = beat101 + beat102;
                    String beatlevel3 = beat101 + beat102 + beat103;
                    String beatlevel4 = beat101 + beat102 + beat103 + beat104;
                    String beatlevel5 = beat101 + beat102 + beat103 + beat104 + beat105;
                    String beatlevel6 = beat101 + beat102 + beat103 + beat104 + beat105 + beat106;
                    String beatlevel7 = beat101 + beat102 + beat103 + beat104 + beat105 + beat106 + beat107;
                    String beatlevel8 = beat101 + beat102 + beat103 + beat104 + beat105 + beat106 + beat107 + beat108;
                    String beatlevel9 = beat101 + beat102 + beat103 + beat104 + beat105 + beat106 + beat107 + beat108 + beat109;
                    String beatlevel10 = beat101 + beat102 + beat103 + beat104 + beat105 + beat106 + beat107 + beat108 + beat109
                            + beat110;
                    String beatlevel11 = beat101 + beat102 + beat103 + beat104 + beat105 + beat106 + beat107 + beat108 + beat109
                            + beat110
                            + beat111;
                    String beatlevel12 = beat101 + beat102 + beat103 + beat104 + beat105 + beat106 + beat107 + beat108 + beat109
                            + beat110
                            + beat111
                            + beat112;

                    //

                    String memorylevel = sp.getString("memorylevel", "1");


                    String textinput = sp.getString("textinput", "");
                    String textinputsecondary = textinput + "4";

                    SharedPreferences.Editor editor = sp.edit();
                    editor.putString("textinput", textinputsecondary);
                    editor.apply();

                    if (!textinputsecondary.equals(beatlevel1) &&
                            !textinputsecondary.equals(beatlevel2) &&
                            !textinputsecondary.equals(beatlevel3) &&
                            !textinputsecondary.equals(beatlevel4) &&
                            !textinputsecondary.equals(beatlevel5) &&
                            !textinputsecondary.equals(beatlevel6) &&
                            !textinputsecondary.equals(beatlevel7) &&
                            !textinputsecondary.equals(beatlevel8) &&
                            !textinputsecondary.equals(beatlevel9) &&
                            !textinputsecondary.equals(beatlevel10) &&
                            !textinputsecondary.equals(beatlevel11) &&
                            !textinputsecondary.equals(beatlevel12)
                    ) {
                        gameover();
                    }


                    //level1
                    if (memorylevel.equals("1") && textinputsecondary.equals(beatlevel1)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "2");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);

                        sequencedisplay2();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 5000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 6000);


                    }


                    //level2
                    if (memorylevel.equals("2") && textinputsecondary.equals(beatlevel2)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "3");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay3();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 6000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 7000);

                    }


                    //level3
                    if (memorylevel.equals("3") && textinputsecondary.equals(beatlevel3)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "4");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay4();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 7000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 8000);

                    }


//level4
                    if (memorylevel.equals("4") && textinputsecondary.equals(beatlevel4)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "5");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay5();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 8000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 9000);
                    }


//level5
                    if (memorylevel.equals("5") && textinputsecondary.equals(beatlevel5)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "6");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay6();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 9000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 10000);

                    }


                    //level6
                    if (memorylevel.equals("6") && textinputsecondary.equals(beatlevel6)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "7");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay7();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 10000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 11000);

                    }


                    //level7
                    if (memorylevel.equals("7") && textinputsecondary.equals(beatlevel7)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "8");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay8();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 11000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 12000);

                    }


                    //level8
                    if (memorylevel.equals("8") && textinputsecondary.equals(beatlevel8)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "9");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay9();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 12000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 13000);
                    }


                    //level9
                    if (memorylevel.equals("9") && textinputsecondary.equals(beatlevel9)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "10");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay10();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 13000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 14000);

                    }


                    //level10
                    if (memorylevel.equals("10") && textinputsecondary.equals(beatlevel10)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "11");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay11();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 14000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 15000);

                    }


//level11
                    if (memorylevel.equals("11") && textinputsecondary.equals(beatlevel11)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        editor.putString("memorylevel", "12");
                        editor.apply();

                        //for showing level status
                        String currentlevel = sp.getString("level", "1");
                        int nextlevelint2 = parseInt(currentlevel) + 1;
                        String nextlevel = new Integer(nextlevelint2).toString();
                        editor.putString("level", nextlevel);
                        editor.apply();
                        //
                        String memorycurrentscore = sp.getString("memoryscore", "1");
                        int nextscoreint2 = parseInt(memorycurrentscore) + 1;
                        String memoryscore = new Integer(nextscoreint2).toString();
                        editor.putString("memoryscore", memoryscore);
                        editor.apply();

                        //
                        level.setText("Nivel: " + nextlevel + " - " + "Puntuación: " + memoryscore);
                        sequencedisplay12();
                        final Handler handleryourturn1 = new Handler();
                        handleryourturn1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(VISIBLE);
                            }
                        }, 15000);
                        final Handler handleryourturn2 = new Handler();
                        handleryourturn2.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                // Do something after 5s = 5000ms
                                yourturn.setVisibility(View.INVISIBLE);
                                editor.putString("lockpressing", "");
                                editor.apply();
                            }
                        }, 16000);

                    }


                    //level12
                    if (memorylevel.equals("12") && textinputsecondary.equals(beatlevel12)) {
                        editor.putString("lockpressing", "1");
                        editor.apply();

                        finalcharacter.setVisibility(VISIBLE);

                    }
                }
            }
        });




    }
    //for full screen display
    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            decorView.setSystemUiVisibility(hideSystemBars());
        }
    }

    private int hideSystemBars() {
        return View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                | View.SYSTEM_UI_FLAG_FULLSCREEN
                | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION;
    }








    public void openmemorysteps(View v) {
        Intent intent = new Intent(this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        //On failure to click beat within the colored range, this textview appears
        startActivity(intent);
        finish();

    }

    public void beatdisplay1() {
        ImageView bright = (ImageView) findViewById(R.id.bright);
        ImageView bright2 = (ImageView) findViewById(R.id.bright2);
        ImageView bright3 = (ImageView) findViewById(R.id.bright3);
        ImageView bright4 = (ImageView) findViewById(R.id.bright4);

        String beat101 = sp.getString("beat1-1", "0");
        if (beat101.equals("1")) {
            bright.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1011 = new Handler();
            handler1011.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat101.equals("2")) {
            bright2.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright2, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1012 = new Handler();
            handler1012.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright2, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat101.equals("3")) {
            bright3.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright3, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1013 = new Handler();
            handler1013.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright3, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat101.equals("4")) {
            bright4.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright4, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1014 = new Handler();
            handler1014.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright4, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

    }


    public void beatdisplay2() {
        ImageView bright = (ImageView) findViewById(R.id.bright);
        ImageView bright2 = (ImageView) findViewById(R.id.bright2);
        ImageView bright3 = (ImageView) findViewById(R.id.bright3);
        ImageView bright4 = (ImageView) findViewById(R.id.bright4);

        String beat102 = sp.getString("beat1-2", "0");
        if (beat102.equals("1")) {
            bright.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1011 = new Handler();
            handler1011.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat102.equals("2")) {
            bright2.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright2, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1012 = new Handler();
            handler1012.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright2, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat102.equals("3")) {
            bright3.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright3, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1013 = new Handler();
            handler1013.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright3, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat102.equals("4")) {
            bright4.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright4, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1014 = new Handler();
            handler1014.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright4, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

    }


    public void beatdisplay3() {
        ImageView bright = (ImageView) findViewById(R.id.bright);
        ImageView bright2 = (ImageView) findViewById(R.id.bright2);
        ImageView bright3 = (ImageView) findViewById(R.id.bright3);
        ImageView bright4 = (ImageView) findViewById(R.id.bright4);

        String beat103 = sp.getString("beat1-3", "0");
        if (beat103.equals("1")) {
            bright.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1011 = new Handler();
            handler1011.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat103.equals("2")) {
            bright2.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright2, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1012 = new Handler();
            handler1012.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright2, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat103.equals("3")) {
            bright3.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright3, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1013 = new Handler();
            handler1013.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright3, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat103.equals("4")) {
            bright4.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright4, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1014 = new Handler();
            handler1014.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright4, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

    }


    public void beatdisplay4() {
        ImageView bright = (ImageView) findViewById(R.id.bright);
        ImageView bright2 = (ImageView) findViewById(R.id.bright2);
        ImageView bright3 = (ImageView) findViewById(R.id.bright3);
        ImageView bright4 = (ImageView) findViewById(R.id.bright4);

        String beat104 = sp.getString("beat1-4", "0");
        if (beat104.equals("1")) {
            bright.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1011 = new Handler();
            handler1011.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat104.equals("2")) {
            bright2.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright2, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1012 = new Handler();
            handler1012.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright2, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat104.equals("3")) {
            bright3.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright3, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1013 = new Handler();
            handler1013.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright3, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat104.equals("4")) {
            bright4.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright4, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1014 = new Handler();
            handler1014.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright4, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

    }

    public void beatdisplay5() {
        ImageView bright = (ImageView) findViewById(R.id.bright);
        ImageView bright2 = (ImageView) findViewById(R.id.bright2);
        ImageView bright3 = (ImageView) findViewById(R.id.bright3);
        ImageView bright4 = (ImageView) findViewById(R.id.bright4);

        String beat105 = sp.getString("beat1-5", "0");
        if (beat105.equals("1")) {
            bright.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1011 = new Handler();
            handler1011.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat105.equals("2")) {
            bright2.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright2, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1012 = new Handler();
            handler1012.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright2, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat105.equals("3")) {
            bright3.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright3, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1013 = new Handler();
            handler1013.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright3, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat105.equals("4")) {
            bright4.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright4, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1014 = new Handler();
            handler1014.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright4, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

    }


    public void beatdisplay6() {
        ImageView bright = (ImageView) findViewById(R.id.bright);
        ImageView bright2 = (ImageView) findViewById(R.id.bright2);
        ImageView bright3 = (ImageView) findViewById(R.id.bright3);
        ImageView bright4 = (ImageView) findViewById(R.id.bright4);

        String beat106 = sp.getString("beat1-6", "0");
        if (beat106.equals("1")) {
            bright.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1011 = new Handler();
            handler1011.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat106.equals("2")) {
            bright2.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright2, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1012 = new Handler();
            handler1012.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright2, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat106.equals("3")) {
            bright3.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright3, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1013 = new Handler();
            handler1013.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright3, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat106.equals("4")) {
            bright4.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright4, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1014 = new Handler();
            handler1014.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright4, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

    }


    public void beatdisplay7() {
        ImageView bright = (ImageView) findViewById(R.id.bright);
        ImageView bright2 = (ImageView) findViewById(R.id.bright2);
        ImageView bright3 = (ImageView) findViewById(R.id.bright3);
        ImageView bright4 = (ImageView) findViewById(R.id.bright4);

        String beat107 = sp.getString("beat1-7", "0");
        if (beat107.equals("1")) {
            bright.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1011 = new Handler();
            handler1011.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat107.equals("2")) {
            bright2.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright2, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1012 = new Handler();
            handler1012.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright2, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat107.equals("3")) {
            bright3.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright3, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1013 = new Handler();
            handler1013.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright3, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat107.equals("4")) {
            bright4.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright4, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1014 = new Handler();
            handler1014.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright4, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

    }

    public void beatdisplay8() {
        ImageView bright = (ImageView) findViewById(R.id.bright);
        ImageView bright2 = (ImageView) findViewById(R.id.bright2);
        ImageView bright3 = (ImageView) findViewById(R.id.bright3);
        ImageView bright4 = (ImageView) findViewById(R.id.bright4);

        String beat108 = sp.getString("beat1-8", "0");
        if (beat108.equals("1")) {
            bright.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1011 = new Handler();
            handler1011.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat108.equals("2")) {
            bright2.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright2, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1012 = new Handler();
            handler1012.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright2, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat108.equals("3")) {
            bright3.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright3, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1013 = new Handler();
            handler1013.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright3, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat108.equals("4")) {
            bright4.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright4, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1014 = new Handler();
            handler1014.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright4, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

    }

    public void beatdisplay9() {
        ImageView bright = (ImageView) findViewById(R.id.bright);
        ImageView bright2 = (ImageView) findViewById(R.id.bright2);
        ImageView bright3 = (ImageView) findViewById(R.id.bright3);
        ImageView bright4 = (ImageView) findViewById(R.id.bright4);

        String beat109 = sp.getString("beat1-9", "0");
        if (beat109.equals("1")) {
            bright.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1011 = new Handler();
            handler1011.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat109.equals("2")) {
            bright2.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright2, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1012 = new Handler();
            handler1012.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright2, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat109.equals("3")) {
            bright3.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright3, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1013 = new Handler();
            handler1013.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright3, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat109.equals("4")) {
            bright4.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright4, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1014 = new Handler();
            handler1014.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright4, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

    }


    public void beatdisplay10() {
        ImageView bright = (ImageView) findViewById(R.id.bright);
        ImageView bright2 = (ImageView) findViewById(R.id.bright2);
        ImageView bright3 = (ImageView) findViewById(R.id.bright3);
        ImageView bright4 = (ImageView) findViewById(R.id.bright4);

        String beat110 = sp.getString("beat1-10", "0");
        if (beat110.equals("1")) {
            bright.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1011 = new Handler();
            handler1011.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat110.equals("2")) {
            bright2.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright2, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1012 = new Handler();
            handler1012.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright2, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat110.equals("3")) {
            bright3.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright3, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1013 = new Handler();
            handler1013.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright3, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat110.equals("4")) {
            bright4.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright4, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1014 = new Handler();
            handler1014.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright4, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

    }

    public void beatdisplay11() {
        ImageView bright = (ImageView) findViewById(R.id.bright);
        ImageView bright2 = (ImageView) findViewById(R.id.bright2);
        ImageView bright3 = (ImageView) findViewById(R.id.bright3);
        ImageView bright4 = (ImageView) findViewById(R.id.bright4);

        String beat111 = sp.getString("beat1-11", "0");
        if (beat111.equals("1")) {
            bright.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1011 = new Handler();
            handler1011.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat111.equals("2")) {
            bright2.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright2, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1012 = new Handler();
            handler1012.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright2, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat111.equals("3")) {
            bright3.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright3, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1013 = new Handler();
            handler1013.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright3, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat111.equals("4")) {
            bright4.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright4, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1014 = new Handler();
            handler1014.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright4, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

    }


    public void beatdisplay12() {
        ImageView bright = (ImageView) findViewById(R.id.bright);
        ImageView bright2 = (ImageView) findViewById(R.id.bright2);
        ImageView bright3 = (ImageView) findViewById(R.id.bright3);
        ImageView bright4 = (ImageView) findViewById(R.id.bright4);

        String beat112 = sp.getString("beat1-12", "0");
        if (beat112.equals("1")) {
            bright.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1011 = new Handler();
            handler1011.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat112.equals("2")) {
            bright2.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright2, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1012 = new Handler();
            handler1012.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright2, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat112.equals("3")) {
            bright3.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright3, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1013 = new Handler();
            handler1013.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright3, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

        if (beat112.equals("4")) {
            bright4.setVisibility(VISIBLE);
            brightobject = brightobject.ofFloat(bright4, "alpha", 0, 0.75f);
            brightobject.setDuration(150);
            brightobject.start();

            final Handler handler1014 = new Handler();
            handler1014.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Do something after 5s = 5000ms
                    brightobject = brightobject.ofFloat(bright4, "alpha", 0.75f, 0);
                    brightobject.setDuration(150);
                    brightobject.start();
                }
            }, 150);
        }

    }








    public void sequencedisplay2() {
        //to save data (in the form of string) that needs to be used in the future onto the phone
        sp = getSharedPreferences("MyUserPrefs", Context.MODE_PRIVATE);
        //on start default settings
        SharedPreferences.Editor editor = sp.edit();
        editor.putString("textinput", "");
        editor.apply();

        final Handler handlerstart0 = new Handler();
        handlerstart0.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                ImageView perfect = (ImageView) findViewById(R.id.perfect);
                perfect.setVisibility(VISIBLE);

                ;
            }
        }, 10);

        final Handler handlerstart01 = new Handler();
        handlerstart01.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                ImageView perfect = (ImageView) findViewById(R.id.perfect);
                perfect.setVisibility(View.INVISIBLE);
            }
        }, 2000);


        final Handler handlerstart1 = new Handler();
        handlerstart1.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay1();
            }
        }, 3000);
        final Handler handlerstart2 = new Handler();
        handlerstart2.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay2();
            }
        }, 4000);
    }

    public void sequencedisplay3() {
        //to save data (in the form of string) that needs to be used in the future onto the phone
        sp = getSharedPreferences("MyUserPrefs", Context.MODE_PRIVATE);
        //on start default settings
        SharedPreferences.Editor editor = sp.edit();
        editor.putString("textinput", "");
        editor.apply();

        final Handler handlerstart0 = new Handler();
        handlerstart0.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                ImageView perfect = (ImageView) findViewById(R.id.perfect);
                perfect.setVisibility(VISIBLE);

                ;
            }
        }, 10);

        final Handler handlerstart01 = new Handler();
        handlerstart01.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                ImageView perfect = (ImageView) findViewById(R.id.perfect);
                perfect.setVisibility(View.INVISIBLE);
            }
        }, 2000);


        final Handler handlerstart1 = new Handler();
        handlerstart1.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay1();
            }
        }, 3000);
        final Handler handlerstart2 = new Handler();
        handlerstart2.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay2();
            }
        }, 4000);
        final Handler handlerstart3 = new Handler();
        handlerstart3.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay3();
            }
        }, 5000);
    }

    public void sequencedisplay4() {
        //to save data (in the form of string) that needs to be used in the future onto the phone
        sp = getSharedPreferences("MyUserPrefs", Context.MODE_PRIVATE);
        //on start default settings
        SharedPreferences.Editor editor = sp.edit();
        editor.putString("textinput", "");
        editor.apply();

        final Handler handlerstart0 = new Handler();
        handlerstart0.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                ImageView perfect = (ImageView) findViewById(R.id.perfect);
                perfect.setVisibility(VISIBLE);

                ;
            }
        }, 10);

        final Handler handlerstart01 = new Handler();
        handlerstart01.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                ImageView perfect = (ImageView) findViewById(R.id.perfect);
                perfect.setVisibility(View.INVISIBLE);
            }
        }, 2000);



        final Handler handlerstart1 = new Handler();
        handlerstart1.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay1();
            }
        }, 3000);
        final Handler handlerstart2 = new Handler();
        handlerstart2.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay2();
            }
        }, 4000);
        final Handler handlerstart3 = new Handler();
        handlerstart3.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay3();
            }
        }, 5000);
        final Handler handlerstart4 = new Handler();
        handlerstart4.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay4();
            }
        }, 6000);

    }

    public void sequencedisplay5() {
        //to save data (in the form of string) that needs to be used in the future onto the phone
        sp = getSharedPreferences("MyUserPrefs", Context.MODE_PRIVATE);
        //on start default settings
        SharedPreferences.Editor editor = sp.edit();
        editor.putString("textinput", "");
        editor.apply();

        final Handler handlerstart0 = new Handler();
        handlerstart0.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                ImageView perfect = (ImageView) findViewById(R.id.perfect);
                perfect.setVisibility(VISIBLE);

                ;
            }
        }, 10);

        final Handler handlerstart01 = new Handler();
        handlerstart01.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                ImageView perfect = (ImageView) findViewById(R.id.perfect);
                perfect.setVisibility(View.INVISIBLE);
            }
        }, 2000);


        final Handler handlerstart1 = new Handler();
        handlerstart1.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay1();
            }
        }, 3000);
        final Handler handlerstart2 = new Handler();
        handlerstart2.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay2();
            }
        }, 4000);
        final Handler handlerstart3 = new Handler();
        handlerstart3.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay3();
            }
        }, 5000);
        final Handler handlerstart4 = new Handler();
        handlerstart4.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay4();
            }
        }, 6000);
        final Handler handlerstart5 = new Handler();
        handlerstart5.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay5();
            }
        }, 7000);

    }
    public void sequencedisplay6() {
        //to save data (in the form of string) that needs to be used in the future onto the phone
        sp = getSharedPreferences("MyUserPrefs", Context.MODE_PRIVATE);
        //on start default settings
        SharedPreferences.Editor editor = sp.edit();
        editor.putString("textinput", "");
        editor.apply();

        final Handler handlerstart0 = new Handler();
        handlerstart0.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                ImageView perfect = (ImageView) findViewById(R.id.perfect);
                perfect.setVisibility(VISIBLE);
            }
        }, 10);

        final Handler handlerstart01 = new Handler();
        handlerstart01.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                ImageView perfect = (ImageView) findViewById(R.id.perfect);
                perfect.setVisibility(View.INVISIBLE);
            }
        }, 2000);


        final Handler handlerstart1 = new Handler();
        handlerstart1.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay1();
            }
        }, 3000);
        final Handler handlerstart2 = new Handler();
        handlerstart2.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay2();
            }
        }, 4000);
        final Handler handlerstart3 = new Handler();
        handlerstart3.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay3();
            }
        }, 5000);
        final Handler handlerstart4 = new Handler();
        handlerstart4.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay4();
            }
        }, 6000);
        final Handler handlerstart5 = new Handler();
        handlerstart5.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay5();
            }
        }, 7000);
        final Handler handlerstart6 = new Handler();
        handlerstart6.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay6();
            }
        }, 8000);

    }

    public void sequencedisplay7() {
        //to save data (in the form of string) that needs to be used in the future onto the phone
        sp = getSharedPreferences("MyUserPrefs", Context.MODE_PRIVATE);
        //on start default settings
        SharedPreferences.Editor editor = sp.edit();
        editor.putString("textinput", "");
        editor.apply();

        final Handler handlerstart0 = new Handler();
        handlerstart0.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                ImageView perfect = (ImageView) findViewById(R.id.perfect);
                perfect.setVisibility(VISIBLE);

                ;
            }
        }, 10);

        final Handler handlerstart01 = new Handler();
        handlerstart01.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                ImageView perfect = (ImageView) findViewById(R.id.perfect);
                perfect.setVisibility(View.INVISIBLE);
            }
        }, 2000);


        final Handler handlerstart1 = new Handler();
        handlerstart1.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay1();
            }
        }, 3000);
        final Handler handlerstart2 = new Handler();
        handlerstart2.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay2();
            }
        }, 4000);
        final Handler handlerstart3 = new Handler();
        handlerstart3.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay3();
            }
        }, 5000);
        final Handler handlerstart4 = new Handler();
        handlerstart4.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay4();
            }
        }, 6000);
        final Handler handlerstart5 = new Handler();
        handlerstart5.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay5();
            }
        }, 7000);
        final Handler handlerstart6 = new Handler();
        handlerstart6.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay6();
            }
        }, 8000);
        final Handler handlerstart7 = new Handler();
        handlerstart7.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay7();
            }
        }, 9000);


    }

    public void sequencedisplay8() {
        //to save data (in the form of string) that needs to be used in the future onto the phone
        sp = getSharedPreferences("MyUserPrefs", Context.MODE_PRIVATE);
        //on start default settings
        SharedPreferences.Editor editor = sp.edit();
        editor.putString("textinput", "");
        editor.apply();

        final Handler handlerstart0 = new Handler();
        handlerstart0.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                ImageView perfect = (ImageView) findViewById(R.id.perfect);
                perfect.setVisibility(VISIBLE);

                ;
            }
        }, 10);

        final Handler handlerstart01 = new Handler();
        handlerstart01.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                ImageView perfect = (ImageView) findViewById(R.id.perfect);
                perfect.setVisibility(View.INVISIBLE);
            }
        }, 2000);


        final Handler handlerstart1 = new Handler();
        handlerstart1.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay1();
            }
        }, 3000);
        final Handler handlerstart2 = new Handler();
        handlerstart2.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay2();
            }
        }, 4000);
        final Handler handlerstart3 = new Handler();
        handlerstart3.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay3();
            }
        }, 5000);
        final Handler handlerstart4 = new Handler();
        handlerstart4.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay4();
            }
        }, 6000);
        final Handler handlerstart5 = new Handler();
        handlerstart5.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay5();
            }
        }, 7000);
        final Handler handlerstart6 = new Handler();
        handlerstart6.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay6();
            }
        }, 8000);
        final Handler handlerstart7 = new Handler();
        handlerstart7.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay7();
            }
        }, 9000);
        final Handler handlerstart8 = new Handler();
        handlerstart8.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay8();
            }
        }, 10000);


    }

    public void sequencedisplay9() {
        //to save data (in the form of string) that needs to be used in the future onto the phone
        sp = getSharedPreferences("MyUserPrefs", Context.MODE_PRIVATE);
        //on start default settings
        SharedPreferences.Editor editor = sp.edit();
        editor.putString("textinput", "");
        editor.apply();

        final Handler handlerstart0 = new Handler();
        handlerstart0.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                ImageView perfect = (ImageView) findViewById(R.id.perfect);
                perfect.setVisibility(VISIBLE);

                ;
            }
        }, 10);

        final Handler handlerstart01 = new Handler();
        handlerstart01.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                ImageView perfect = (ImageView) findViewById(R.id.perfect);
                perfect.setVisibility(View.INVISIBLE);
            }
        }, 2000);


        final Handler handlerstart1 = new Handler();
        handlerstart1.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay1();
            }
        }, 3000);
        final Handler handlerstart2 = new Handler();
        handlerstart2.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay2();
            }
        }, 4000);
        final Handler handlerstart3 = new Handler();
        handlerstart3.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay3();
            }
        }, 5000);
        final Handler handlerstart4 = new Handler();
        handlerstart4.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay4();
            }
        }, 6000);
        final Handler handlerstart5 = new Handler();
        handlerstart5.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay5();
            }
        }, 7000);
        final Handler handlerstart6 = new Handler();
        handlerstart6.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay6();
            }
        }, 8000);
        final Handler handlerstart7 = new Handler();
        handlerstart7.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay7();
            }
        }, 9000);
        final Handler handlerstart8 = new Handler();
        handlerstart8.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay8();
            }
        }, 10000);
        final Handler handlerstart9 = new Handler();
        handlerstart9.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay9();
            }
        }, 11000);



    }

    public void sequencedisplay10() {
        //to save data (in the form of string) that needs to be used in the future onto the phone
        sp = getSharedPreferences("MyUserPrefs", Context.MODE_PRIVATE);
        //on start default settings
        SharedPreferences.Editor editor = sp.edit();
        editor.putString("textinput", "");
        editor.apply();

        final Handler handlerstart0 = new Handler();
        handlerstart0.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                ImageView perfect = (ImageView) findViewById(R.id.perfect);
                perfect.setVisibility(VISIBLE);

                ;
            }
        }, 10);

        final Handler handlerstart01 = new Handler();
        handlerstart01.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                ImageView perfect = (ImageView) findViewById(R.id.perfect);
                perfect.setVisibility(View.INVISIBLE);
            }
        }, 2000);

        final Handler handlerstart1 = new Handler();
        handlerstart1.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay1();
            }
        }, 3000);
        final Handler handlerstart2 = new Handler();
        handlerstart2.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay2();
            }
        }, 4000);
        final Handler handlerstart3 = new Handler();
        handlerstart3.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay3();
            }
        }, 5000);
        final Handler handlerstart4 = new Handler();
        handlerstart4.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay4();
            }
        }, 6000);
        final Handler handlerstart5 = new Handler();
        handlerstart5.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay5();
            }
        }, 7000);
        final Handler handlerstart6 = new Handler();
        handlerstart6.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay6();
            }
        }, 8000);
        final Handler handlerstart7 = new Handler();
        handlerstart7.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay7();
            }
        }, 9000);
        final Handler handlerstart8 = new Handler();
        handlerstart8.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay8();
            }
        }, 10000);
        final Handler handlerstart9 = new Handler();
        handlerstart9.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay9();
            }
        }, 11000);
        final Handler handlerstart10 = new Handler();
        handlerstart10.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay9();
            }
        }, 12000);


    }

    public void sequencedisplay11() {
        //to save data (in the form of string) that needs to be used in the future onto the phone
        sp = getSharedPreferences("MyUserPrefs", Context.MODE_PRIVATE);
        //on start default settings
        SharedPreferences.Editor editor = sp.edit();
        editor.putString("textinput", "");
        editor.apply();

        final Handler handlerstart0 = new Handler();
        handlerstart0.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                ImageView perfect = (ImageView) findViewById(R.id.perfect);
                perfect.setVisibility(VISIBLE);
                ;
            }
        }, 10);

        final Handler handlerstart01 = new Handler();
        handlerstart01.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                ImageView perfect = (ImageView) findViewById(R.id.perfect);
                perfect.setVisibility(View.INVISIBLE);
            }
        }, 2000);

        final Handler handlerstart1 = new Handler();
        handlerstart1.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay1();
            }
        }, 3000);
        final Handler handlerstart2 = new Handler();
        handlerstart2.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay2();
            }
        }, 4000);
        final Handler handlerstart3 = new Handler();
        handlerstart3.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay3();
            }
        }, 5000);
        final Handler handlerstart4 = new Handler();
        handlerstart4.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay4();
            }
        }, 6000);
        final Handler handlerstart5 = new Handler();
        handlerstart5.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay5();
            }
        }, 7000);
        final Handler handlerstart6 = new Handler();
        handlerstart6.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay6();
            }
        }, 8000);
        final Handler handlerstart7 = new Handler();
        handlerstart7.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay7();
            }
        }, 9000);
        final Handler handlerstart8 = new Handler();
        handlerstart8.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay8();
            }
        }, 10000);
        final Handler handlerstart9 = new Handler();
        handlerstart9.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay9();
            }
        }, 11000);
        final Handler handlerstart10 = new Handler();
        handlerstart10.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay10();
            }
        }, 12000);
        final Handler handlerstart11 = new Handler();
        handlerstart11.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay11();
            }
        }, 13000);


    }

    public void sequencedisplay12() {
        //to save data (in the form of string) that needs to be used in the future onto the phone
        sp = getSharedPreferences("MyUserPrefs", Context.MODE_PRIVATE);
        //on start default settings
        SharedPreferences.Editor editor = sp.edit();
        editor.putString("textinput", "");
        editor.apply();

        final Handler handlerstart0 = new Handler();
        handlerstart0.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                ImageView perfect = (ImageView) findViewById(R.id.perfect);
                perfect.setVisibility(VISIBLE);
                ;

            }
        }, 10);

        final Handler handlerstart01 = new Handler();
        handlerstart01.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                ImageView perfect = (ImageView) findViewById(R.id.perfect);
                perfect.setVisibility(View.INVISIBLE);
            }
        }, 2000);

        final Handler handlerstart1 = new Handler();
        handlerstart1.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay1();
            }
        }, 3000);
        final Handler handlerstart2 = new Handler();
        handlerstart2.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay2();
            }
        }, 4000);
        final Handler handlerstart3 = new Handler();
        handlerstart3.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay3();
            }
        }, 5000);
        final Handler handlerstart4 = new Handler();
        handlerstart4.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay4();
            }
        }, 6000);
        final Handler handlerstart5 = new Handler();
        handlerstart5.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay5();
            }
        }, 7000);
        final Handler handlerstart6 = new Handler();
        handlerstart6.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay6();
            }
        }, 8000);
        final Handler handlerstart7 = new Handler();
        handlerstart7.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay7();
            }
        }, 9000);
        final Handler handlerstart8 = new Handler();
        handlerstart8.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay8();
            }
        }, 10000);
        final Handler handlerstart9 = new Handler();
        handlerstart9.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay9();
            }
        }, 11000);
        final Handler handlerstart10 = new Handler();
        handlerstart10.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay10();
            }
        }, 12000);
        final Handler handlerstart11 = new Handler();
        handlerstart11.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay11();
            }
        }, 13000);
        final Handler handlerstart12 = new Handler();
        handlerstart12.postDelayed(new Runnable() {
            @Override
            public void run() {
                // Do something after 5s = 5000ms

                beatdisplay12();
            }
        }, 14000);


    }

    public void gameover() {
        ImageView frame = (ImageView) findViewById(R.id.frame);
        frame.setVisibility(View.VISIBLE);
        frame.setAlpha(230);

        // Espera 2 segundos antes de regresar a la actividad anterior
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                finish();
            }
        }, 2000); // 2000 milisegundos = 2 segundos
    }
}