package com.example.calculator;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.calculator.databinding.ActivityMainBinding;

import org.mariuszgromada.math.mxparser.Expression;

public class MainActivity extends AppCompatActivity {

    ActivityMainBinding mainBinding;
    String number = null;
    int openbracket=0;
    int closebracket=0;
    boolean operator = false;
    boolean dot = false;
    boolean buttonequalscontrol= false;
    // if the variable is not null then it willl be added at the end of the number on screen
    //if variable is null then means that there is no no. on the screen and the number that user clicks will appear on screen
String result ="";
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


        });
        mainBinding.two.setOnClickListener(v -> {
            onNumberClicked("2");


        });
        mainBinding.three.setOnClickListener(v -> {
            onNumberClicked("3");


        });
        mainBinding.four.setOnClickListener(v -> {
            onNumberClicked("4");


        });
        mainBinding.five.setOnClickListener(v -> {
            onNumberClicked("5");


        });
        mainBinding.six.setOnClickListener(v -> {
            onNumberClicked("6");


        });
        mainBinding.seven.setOnClickListener(v -> {
            onNumberClicked("7");


        });
        mainBinding.eight.setOnClickListener(v -> {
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
            if (closebracket < openbracket) {
                onParClicked(")");
                closebracket++;
            }
        });


        mainBinding.add.setOnClickListener(v -> {

            if (!operator && !dot) { // this means that previously no operator should be pressed

                if (number == null) {

                    number = "0+";
                } else if(buttonequalscontrol){
                    number= result+ "+";
                }



                else {
                    number += "+";
                }
            }
            mainBinding.textViewresult.setText(number);
            operator = true;
            dot = true;
            buttonequalscontrol= false;
        });

        mainBinding.divide.setOnClickListener(v -> {

            if (!operator && !dot) { // this means that previously no operator should be pressed

                if (number == null) {

                    number = "0/";
                } else if(buttonequalscontrol){
                    number= result+ "/";}else {
                    number += "/";
                }
            }
            mainBinding.textViewresult.setText(number);
            operator = true;
            dot = true;
        });
        mainBinding.minus.setOnClickListener(v -> {

            if (!operator && !dot) { // this means that previously no operator should be pressed

                if (number == null) {

                    number = "0-";
                } else if(buttonequalscontrol){
                    number= result+ "+";}
                else {
                    number += "-";
                }
            }
            mainBinding.textViewresult.setText(number);
            operator = true;
            dot = true;
        });
        mainBinding.multi.setOnClickListener(v -> {

            if (!operator && !dot) { // this means that previously no operator should be pressed

                if (number == null) {

                    number = "0*";
                } else if (buttonequalscontrol) {
                    number = result + "+";
                } else {
                    number += "*";
                }
                mainBinding.textViewresult.setText(number);
                operator = true;
                dot = true;
            }
        });

        mainBinding.dot.setOnClickListener(v -> {

            if (!dot && !operator) {
                if (number == null) {

                    number = "0.";
                    mainBinding.textViewresult.setText(number);
                    dot = true;
                    operator = true;
                } else {


                    String expressionafterlastoperator = "";
                    String lastCharacter;
                    hi:
                    for (int i = number.length() - 1; i > 0; i--) {//this loop will read all the characters in the number we have typed

                        lastCharacter = String.valueOf(number.charAt(i));
                        switch (lastCharacter) {
                            case "+":
                            case "-":
                            case "*":
                            case "/":
                                break hi;

                            default:
                                expressionafterlastoperator = lastCharacter.concat(expressionafterlastoperator);
                                break;

                        }
                    }
                    if (!expressionafterlastoperator.contains(".")) {
                        number += ".";


                        mainBinding.textViewresult.setText(number);
                        dot = true;
                        operator = true;
                    }
                }
            }
        });

        mainBinding.ac.setOnClickListener(v -> {
                    clickedOnAc();


                });
        
        
        mainBinding.del.setOnClickListener(v -> {

                    if (number == null || number.length() == 1) {
                        clickedOnAc();
                    } else {

                        String lastchar;

                        lastchar = String.valueOf(number.charAt(number.length() - 1));
                        switch (lastchar) {
                            case "+":
                            case "-":
                            case "*":
                            case "/":
                            case ".":
                                operator = false;
                                dot = false;

                            number = number.substring(0,number.length()-1);
                            mainBinding.textViewresult.setText(number);
                                break;
                        }
                        lastchar = String.valueOf(number.charAt(number.length() - 1));
                        switch (lastchar) {
                            case "+":
                            case "-":
                            case "*":
                            case "/":
                            case ".":
                                operator = true;
                                dot = true;

                            number = number.substring(0, number.length() - 1);
                            mainBinding.textViewresult.setText(number);
                                break;


                        }
                    }
                });


        mainBinding.equal.setOnClickListener(v -> {
            String expressionForCalculate = mainBinding.textViewresult.getText().toString();
            Expression expression = new Expression(expressionForCalculate);
             result = String.valueOf(expression.calculate());
             mainBinding.textViewresult.setText(result);
            mainBinding.textviewhistory.setText(expressionForCalculate.concat("=").concat(result));


            buttonequalscontrol=true;
            dot= false;
            operator=false;
            openbracket= 0;
            closebracket= 0;

        });




        //method called on number clicked write necessary code and call this in click button of buttons




      


}

    private void clickedOnAc() {

        number = null;
        mainBinding.textViewresult.setText("0");

        mainBinding.textviewhistory.setText("0");
        operator = false;
        dot = false;
    }

    private void onParClicked(String ClickedPar) {
        if (number == null || buttonequalscontrol) {
            number = ClickedPar;

        } else {
            number += ClickedPar;
        }
        mainBinding.textViewresult.setText(number);
        dot = true;
        buttonequalscontrol=false;

    }


    private void onNumberClicked(String Clickednumber) {


            if (number == null || buttonequalscontrol) {
                number = Clickednumber;

            } else {
                number += Clickednumber;
            }
            mainBinding.textViewresult.setText(number);
            operator = false;
            dot = false;
            buttonequalscontrol=false;
        }
}


