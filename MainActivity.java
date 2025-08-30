package com.example.kalkulaka;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.graphics.Insets;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Objects;

public class MainActivity extends AppCompatActivity {
    private Button add;
    private Button sub;
    private Button mult;
    private Button divis;
    private TextView textView;

    String mthOperation = "";
    String strFirstNum = "";
    String strSecondNum = "";
    String button_id;

    boolean enteredFirstNum = false;

    Integer firstNum = 0;
    Integer secondNum = 0;
    Integer finalOutput = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        //najdeme widgety pomocí id ktere jsou jim prirazeny podle konvence

        add = (Button) findViewById(R.id.add);
        sub = (Button) findViewById(R.id.sub);
        mult = (Button) findViewById(R.id.mult);
        divis = (Button) findViewById(R.id.divis);
        textView = (TextView) findViewById(R.id.textView);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public void calcInp(View v) {
        Button btn = (Button) v;
        button_id = getResources().getResourceEntryName(btn.getId());

        String buttonText = btn.getText().toString();
        //nastaveni textu v poli na vysledek souctu
        //String.valueOf je metoda ktera prevadi vsemozne datove typy na string
        if (Objects.equals(button_id, "add") || Objects.equals(button_id, "sub") || Objects.equals(button_id, "mult") || Objects.equals(button_id, "divis") ){
            //math input handling
            mthOperation = button_id;
            enteredFirstNum = true;
            textView.setText(buttonText);
        } else if (Objects.equals(button_id, "ac")) {
            //clearing every input and display
            textView.setText("0");
            mthOperation = "";
            strFirstNum = "";
            strSecondNum = "";
            enteredFirstNum = false;
            //clearing vals
            firstNum = 0;
            secondNum = 0;
            finalOutput = 0;
        } else if (Objects.equals(button_id, "equals")) {
            //displaying the solution for the equation based on what the inputed mathematical operation is
            switch(mthOperation){
                case "add":
                    finalOutput = firstNum + secondNum;
                    textView.setText(String.valueOf(finalOutput));
                    firstNum = finalOutput;
                    secondNum = 0;
                    strSecondNum = "";
                    break;
                case "sub":
                    finalOutput = firstNum - secondNum;
                    textView.setText(String.valueOf(finalOutput));
                    firstNum = finalOutput;
                    secondNum = 0;
                    strSecondNum = "";
                    break;
                case "mult":
                    finalOutput = firstNum * secondNum;
                    textView.setText(String.valueOf(finalOutput));
                    firstNum = finalOutput;
                    secondNum = 0;
                    strSecondNum = "";
                    break;
                case "divis":
                    if (secondNum != 0) {
                        finalOutput = firstNum / secondNum;
                        textView.setText(String.valueOf(finalOutput));
                        firstNum = finalOutput;
                        secondNum = 0;
                        strSecondNum = "";
                        break;
                    }
                    else{
                        textView.setText("nulou nelze dělit");
                        break;
                    }
            }
        } else if (Integer.parseInt(buttonText) <= 9 && Integer.parseInt(buttonText) >= 0){
            //number imput handling
            if (enteredFirstNum == false) {
                //user is inputting the first number
                //the string from the button text/number is added to the first number
                strFirstNum = strFirstNum + buttonText;
                //catching if there is a zero in the beginning of the string and removing the zero
                if (strFirstNum.indexOf("0") == 0) {
                    StringBuilder sb = new StringBuilder(strFirstNum);
                    sb.deleteCharAt(0);
                    strFirstNum = sb.toString();
                }
                //converting string to integer and displaying it
                firstNum = Integer.parseInt(strFirstNum);
                textView.setText(strFirstNum);
            } else {
                //user is inputting the second number
                //the string from the button text/number is added to the first number
                strSecondNum = strSecondNum + buttonText;
                //catching if there is a zero in the beginning of the string and removing the zero
                if (strSecondNum.indexOf("0") == 0) {
                    StringBuilder sbb = new StringBuilder(strSecondNum);
                    sbb.deleteCharAt(0);
                    strSecondNum = sbb.toString();
                }
                //converting string to integer and displaying it
                secondNum = Integer.parseInt(strSecondNum);
                textView.setText(strSecondNum);
            }
        }
    }
}
