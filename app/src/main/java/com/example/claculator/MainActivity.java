package com.example.claculator;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity  implements View.OnClickListener {


    Button b1, b2, b3, b4, b5, b6, b7, b8, b9, cancelBtn, perbtn, c1btn, divbtn, mul, btnsub, add, eqlbtn, dblzero, zero, dotbtn,advance;

    TextView res;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);



        //java variables with XML views
        res = findViewById(R.id.result);
        b1 = findViewById(R.id.btn1);
        b2 = findViewById(R.id.btn2);
        b3 = findViewById(R.id.btn3);
        b4 = findViewById(R.id.btn4);
        b5 = findViewById(R.id.btn5);
        b6 = findViewById(R.id.btn6);
        b7 = findViewById(R.id.btn7);
        b8 = findViewById(R.id.btn8);
        b9 = findViewById(R.id.btn9);
        zero = findViewById(R.id.zeroBtn);
        add = findViewById(R.id.btnAdd);
        perbtn = findViewById(R.id.perBtn);
        mul = findViewById(R.id.btnMul);
        cancelBtn = findViewById(R.id.cancel_button);
        c1btn = findViewById(R.id.c1Btn);
        divbtn = findViewById(R.id.divBtn);
        btnsub = findViewById(R.id.btnSub);
        eqlbtn = findViewById(R.id.eqlBtn);
        dblzero = findViewById(R.id.dblZero);
        dotbtn = findViewById(R.id.dotBtn);
        advance=findViewById(R.id.adv);


        //Adding ckiclListeners
        b1.setOnClickListener(this);
        b2.setOnClickListener(this);
        b3.setOnClickListener(this);
        b4.setOnClickListener(this);
        b5.setOnClickListener(this);
        b6.setOnClickListener(this);
        b7.setOnClickListener(this);
        b8.setOnClickListener(this);
        b9.setOnClickListener(this);
        zero.setOnClickListener(this);
        add.setOnClickListener(this);
        perbtn.setOnClickListener(this);
        cancelBtn.setOnClickListener(this);
        mul.setOnClickListener(this);
        c1btn.setOnClickListener(this);
        divbtn.setOnClickListener(this);
        btnsub.setOnClickListener(this);
        eqlbtn.setOnClickListener(this);
        dblzero.setOnClickListener(this);
        dotbtn.setOnClickListener(this);
        res.setOnClickListener(this);
        advance.setOnClickListener(this);

       try {
           Intent i = getIntent();
           String s1 = i.getStringExtra("myValue");

           res.setText(s1);
       }catch(Exception e){
           res.setText("");
       }
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu)
    {
        MenuInflater inflater= getMenuInflater();
        inflater.inflate(R.menu.my_menu,menu);

        return true;
    }




    @Override
    public void onClick(View v) {


        int viewid = v.getId();

        //appending numbers to the screen
        if (viewid == R.id.btn1)
            res.setText(res.getText().toString() + "1");

        if (viewid == R.id.btn2)
            res.setText(res.getText().toString() + "2");
        if (viewid == R.id.btn3)
            res.setText(res.getText().toString() + "3");
        if (viewid == R.id.btn4)
            res.setText(res.getText().toString() + "4");
        if (viewid == R.id.btn5)
            res.setText(res.getText().toString() + "5");
        if (viewid == R.id.btn6)
            res.setText(res.getText().toString() + "6");
        if (viewid == R.id.btn7)
            res.setText(res.getText().toString() + "7");
        if (viewid == R.id.btn8)
            res.setText(res.getText().toString() + "8");
        if (viewid == R.id.btn9)
            res.setText(res.getText().toString() + "9");
        if (viewid == R.id.dblZero)
            res.setText(res.getText().toString() + "00");
        if (viewid == R.id.zeroBtn)
            res.setText(res.getText().toString() + "0");


        //Advance button
        if(viewid==R.id.adv){
            Intent myIntent=new Intent(MainActivity.this, MainActivity2.class);
myIntent.putExtra(("myValue2"), res.getText());
            startActivity(myIntent);
        }








        //operators
        //Division button
        if (viewid == R.id.divBtn)
            res.setText(res.getText().toString() + "÷");


        //dot button
        if (viewid == R.id.dotBtn) {
            String current = res.getText().toString();

            int lastOperator = Math.max(
                    Math.max(current.lastIndexOf('+'), current.lastIndexOf('-')),
                    Math.max(current.lastIndexOf('×'), current.lastIndexOf('÷'))
            );

            String lastNumber = current.substring(lastOperator + 1);

            if (!lastNumber.contains(".")) {
                if (lastNumber.isEmpty()) {
                    current = current + "0";
                }

                res.setText(current + ".");
            }
        }

        //Add button
        if (viewid == R.id.btnAdd)
            res.setText(res.getText().toString() + "+");

        //Subtraction button
        if (viewid == R.id.btnSub)
            res.setText(res.getText().toString() + "-");


        if (viewid == R.id.result)
            res.setText(res.getText().toString() + " ");


        //Multiplication button
        if (viewid == R.id.btnMul)
            res.setText(res.getText().toString() + "×");

        // Percentage button
        if (viewid == R.id.perBtn) {
            String s1 = res.getText().toString();

            if (!s1.isEmpty()) {
                double num = Double.parseDouble(s1);
                double result = num / 100;

                res.setText(String.valueOf(result));
            }
        }

           /* if(viewid==R.id.eqlBtn)
            {
                Expression expression = new ExpressionBuilder("3 + 4 * (2 - 1)").build();
                double result = expression.evaluate();
            }
            */
        if (viewid == R.id.cancel_button) {
            res.setText("");
        }

        //backspace button
        if (viewid == R.id.c1Btn) {
            String s1 = res.getText().toString();
            String s2 = "";
            int length = s1.length();

            if (length > 0) {
                for (int i = 0; i < length - 1; i++) {
                    s2 = s2 + s1.charAt(i);
                }

                res.setText(s2);
            }
        }

        // Evaluate the full expression when "=" is clicked
        if (viewid == R.id.eqlBtn) {
            String formula = res.getText().toString();

            if (formula.isEmpty()) return;

            // Convert calculator symbols into Java mathematical operators
            formula = formula.replace("×", "*");
            formula = formula.replace("÷", "/");

            try {
                Expression expression = new ExpressionBuilder(formula).build();
                double result = expression.evaluate();

                if (result == (long) result) {
                    res.setText(String.valueOf((long) result));
                } else {
                    res.setText(String.valueOf(result));
                }

            } catch (Exception e) {
                res.setText("Error");
            }
        }
    }
    public boolean onOptionsItemSelected(MenuItem item){
        if(item.getItemId()==R.id.adv_btnID){
            Intent myIntent=new Intent(MainActivity.this, MainActivity2.class);
            myIntent.putExtra(("myValue2"), res.getText());
            startActivity(myIntent);

        }
        return true;
    }
    }
