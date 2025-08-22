package com.example.calculator;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.calculator.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    ActivityMainBinding mainBinding;
    String number = null;
    int openbracket=0;
    int closebracket=0;
    boolean operator = false;
    boolean dot = false;
    // if the variable is not null then it willl be added at the end of the number on screen
    //if variable is null then means that there is no no. on the screen and the number that user clicks will appear on screen

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mainBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mainBinding.getRoot());
        // reprsents activity main design.
        //no longer use findviewbyid

        mainBinding.zero.setOnClickListener(v -> {
            onNumberClicked("0");


        });
        mainBinding.one.setOnClickListener(v -> {
            onNumberClicked("1");


        }); mainBinding.two.setOnClickListener(v -> {
            onNumberClicked("2");


        }); mainBinding.three.setOnClickListener(v -> {
            onNumberClicked("3");


        }); mainBinding.four.setOnClickListener(v -> {
            onNumberClicked("4");


        }); mainBinding.five.setOnClickListener(v -> {
            onNumberClicked("5");


        }); mainBinding.six.setOnClickListener(v -> {
            onNumberClicked("6");


        }); mainBinding.seven.setOnClickListener(v -> {
            onNumberClicked("7");


        }); mainBinding.eight.setOnClickListener(v -> {
            onNumberClicked("8");


        });
        mainBinding.nine.setOnClickListener(v -> {
            onNumberClicked("9");


        });
        mainBinding.bracket.setOnClickListener(v -> {
            onParClicked("(");
            openbracket++;
        });
        mainBinding.bracket2.setOnClickListener(v -> {
            if(closebracket<openbracket) {
                onParClicked(")");
                closebracket++;
            }
        });
        mainBinding.add.setOnClickListener(v -> {

            if(!operator && !dot){ // this means that previously no operator should be pressed

                if(number== null){

                    number="0+";
                }
                else{
                    number="+";
                }
            }
            mainBinding.textViewresult.setText(number);
            operator=true;
            dot = true;
        });

        mainBinding.divide.setOnClickListener(v -> {

            if(!operator && !dot){ // this means that previously no operator should be pressed

                if(number== null){

                    number="0/";
                }
                else{
                    number="/";
                }
            }
            mainBinding.textViewresult.setText(number);
            operator=true;
            dot = true;
        });
        mainBinding.minus.setOnClickListener(v -> {

            if(!operator &&  !dot){ // this means that previously no operator should be pressed

                if(number== null){

                    number="0-";
                }
                else{
                    number="-";
                }
            }
            mainBinding.textViewresult.setText(number);
            operator=true;
            dot = true;
        });
        mainBinding.multi.setOnClickListener(v -> {

            if(!operator && !dot) { // this means that previously no operator should be pressed

                if(number== null){

                    number="0*";
                }
                else{
                    number="*";
                }
            }
            mainBinding.textViewresult.setText(number);
            operator=true;
            dot = true;

        });

        mainBinding.dot.setOnClickListener(v ->{

            if(!dot && !operator){
                if(number == null){

                    number = "0.";
                }else{
                number +=".";
            }
                mainBinding.textViewresult.setText(number);
                dot=true;
operator = true;

        });


        //method called on number clicked write necessary code and call this in click button of buttons
public void onNumberClicked(String Clickednumber){

        if(number==null){
            number=Clickednumber;

        }
        else{
            number += Clickednumber;
        }
        mainBinding.textViewresult.setText(number);
        operator=false;
        dot= false;
}

    public void onParClicked(String ClickedPar){

        if(number==null){
            number=ClickedPar;

        }
        else{
            number += ClickedPar;
        }
        mainBinding.textViewresult.setText(number);
        dot = true;
    }

        }
