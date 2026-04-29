package com.example.memblu11;

import static android.app.ProgressDialog.show;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.TestLooperManager;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

public class JuegoCuidador1 extends AppCompatActivity {

    private  int emptyX=3;
    private int emptyY=3;
    private RelativeLayout group;
    private Button[][] buttons;
    private int [] tiles;
    private TextView textViewSteps;
    private int stepCount=0;
    private TextView textViewTime;
    private Timer timer;
    private int timeCount =0;
    private Button bottonRevolver ;
    private Button buttonDetenerTime;
    private  boolean isTime;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_juego_cuidador1);

        loadView();
        loadNumbers();
        generateNumbers();
        loadDataToViews();
    }

    private void loadDataToViews(){
        group= findViewById(R.id.grupoBotones);
        textViewSteps=findViewById(R.id.text_view_steps);
        textViewTime=findViewById(R.id.textViewTime);



        emptyX=3;
        emptyY=3;

        for(int i=0; i<group.getChildCount()-1;i++){
            buttons[i/4][i%4].setText(String.valueOf(tiles[i]));
            buttons[i/4][i%4].setBackgroundResource(android.R.drawable.btn_default);

        }
        buttons[emptyX][emptyY].setText("");
        buttons[emptyX][emptyY].setBackgroundColor(ContextCompat.getColor(this,R.color.freeButton));

    }

    private  void generateNumbers(){
       int n = 15;
        Random random =new Random();
        while(n>1){

            int randomNum=random.nextInt(n--);
            int temp=tiles[randomNum];
            tiles[randomNum]=tiles[n];
            tiles[n]=temp;
        }

        if(!isSolvable())
            generateNumbers();


    }
    private boolean isSolvable(){
        int countInversions=0;
        for(int i=0; i<15; i++){
            for(int j=0; j<i;j++){
                if (tiles[j] > tiles[i]) {
                    countInversions++;
                }
            }
        }
        return  countInversions%2==0;

    }

    private  void loadNumbers(){
        tiles= new int[16];
        for(int i=0; i<group.getChildCount()-1;i++){
            tiles[i]=i+1;

        }


    }

    private void  loadTimer(){
        isTime=true;
        timer=new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {

                timeCount++;
                setTime(timeCount);

            }
        },1000,1000
        );
    }
    private void setTime(int timeCount){
        int second=timeCount%60;
        int hour=timeCount/3600;
        int minute=(timeCount-hour*3600)/60;

        textViewTime.setText(String.format("Time:%02d:%02d:%02d",hour,minute,second));
    }

    private void loadView(){
        group=findViewById(R.id.grupoBotones);
        textViewSteps=findViewById(R.id.text_view_steps);
        textViewTime=findViewById(R.id.textViewTime);
        bottonRevolver=findViewById(R.id.bottonRevolver);
        buttonDetenerTime=findViewById(R.id.buttonDetenerTime);

        loadTimer();
         buttons= new Button[4][4];
         for(int i=0; i<group.getChildCount();i++){
             buttons[i/4][i%4]=(Button) group.getChildAt(i);

         }
        bottonRevolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                generateNumbers();
                loadDataToViews();
            }
        });
        buttonDetenerTime.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(isTime){
                    timer.cancel();
                    buttonDetenerTime.setText("Continuar");
                    isTime=false;
                    for(int i=0;i<group.getChildCount();i++){
                        buttons[i/4][i%4].setClickable(false);

                    }
                }else{

                    loadTimer();
                    buttonDetenerTime.setText("Detener");
                    for(int i=0;i<group.getChildCount();i++){
                        buttons[i/4][i%4].setClickable(true);

                    }


                }
            }
        });


    }

    public void buttonClick(View view){


        Button button=(Button) view;

        int x=button.getTag().toString().charAt(0)-'0';
        int y=button.getTag().toString().charAt(1)-'0';
        if((Math.abs(emptyX-x)==1&&emptyY==y)||(Math.abs(emptyY-y)==1&&emptyX==x)){
            buttons[emptyX][emptyY].setText(button.getText().toString());
            buttons[emptyX][emptyY].setBackgroundResource(android.R.drawable.btn_default);
            button.setText("");
            button.setBackgroundColor(ContextCompat.getColor(this,R.color.freeButton));
            emptyX=x;
            emptyY=y;
            stepCount++;
            textViewSteps.setText("Intentos:"+stepCount);
            checkWin();




        }
    }

    private void checkWin() {
        boolean isWin = false;
        if (emptyX == 3 && emptyY == 3) {
            for (int i = 0; i < group.getChildCount() - 1; i++) {
                if (buttons[i / 4][i % 4].getText().toString().equals(String.valueOf(i + 1))) {
                    isWin = true;
                } else {
                    isWin = false;
                    break;
                }
            }
        }

        if (isWin) {
            // Desactiva el temporizador y botones al ganar
            timer.cancel();
            bottonRevolver.setClickable(false);
            buttonDetenerTime.setClickable(false);
            for (int i = 0; i < group.getChildCount(); i++) {
                buttons[i / 4][i % 4].setClickable(false);
            }

            // Llama al diálogo de victoria
            showWinDialog();
        }
    }

    private void showWinDialog() {
        // Crea el diálogo personalizado
        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.dialog_win);
        dialog.setCancelable(false);

        // Carga el GIF con Glide
        ImageView gifImageView = dialog.findViewById(R.id.winGif);
        Glide.with(this).asGif().load(R.drawable.ganarcuidador).into(gifImageView);

        TextView message = dialog.findViewById(R.id.winMessage);
        message.setText("¡Haz ganado!\nIntentos: " + stepCount);

        // Muestra el diálogo
        dialog.show();

        // Programa el cierre del diálogo y redirige a InicioJuegoCuidador1 después de 10 segundos
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            dialog.dismiss();
            Intent intent = new Intent(this, InicioJuegoCuidador1.class);
            startActivity(intent);
            finish();
        }, 10000); // Duración del diálogo de 10 segundos
    }


    }
