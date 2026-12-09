package com.example.claculator;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity implements View.OnClickListener {

    Button  sinb,cosb,tanb,pib,lnb,logb,oneby,eb,exb,eSquar,eyb,pmb,radb,degb,parab,para2b,invb,rootb,modeb,basic;
    TextView result2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main2);

        result2 = findViewById(R.id.result2);

        sinb =findViewById(R.id.sin_btn);
        cosb=findViewById(R.id.cos_btn);
        tanb=findViewById(R.id.tan_btn);
        pib=findViewById(R.id.pi_btn);
        lnb=findViewById(R.id.ln_btn);
        logb=findViewById(R.id.log_btn);
        oneby=findViewById(R.id.btn1by);
        eb=findViewById(R.id.e_btn);
        exb=findViewById(R.id.ex_btn);
        eSquar=findViewById(R.id.e_squar);
        eyb=findViewById(R.id.eY_btn);
        pmb=findViewById(R.id.plus_minus);
        radb=findViewById(R.id.rad_btn);
        degb=findViewById(R.id.deg_btn);
        parab=findViewById(R.id.para_btn);
        para2b=findViewById(R.id.para2_btn);
        invb=findViewById(R.id.inv_btn);
        rootb=findViewById(R.id.root_btn);
        modeb=findViewById(R.id.mode_x);
        basic =findViewById(R.id.basic_btn);

        sinb.setOnClickListener(this);
        cosb.setOnClickListener(this);
        tanb.setOnClickListener(this);
        pib.setOnClickListener(this);
        lnb.setOnClickListener(this);
        logb.setOnClickListener(this);
        oneby.setOnClickListener(this);
        eb.setOnClickListener(this);
        exb.setOnClickListener(this);
        eSquar.setOnClickListener(this);
        eyb.setOnClickListener(this);
        pmb.setOnClickListener(this);
        radb.setOnClickListener(this);
        degb.setOnClickListener(this);
        parab.setOnClickListener(this);
        para2b.setOnClickListener(this);
        invb.setOnClickListener(this);
        rootb.setOnClickListener(this);
        modeb.setOnClickListener(this);
        basic.setOnClickListener(this);


        try{
            Intent i=getIntent();
            String s1=i.getStringExtra("myValue2");
            result2.setText(s1);
        }catch(Exception e){
            result2.setText("");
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

        int id=v.getId();
        if(v.getId()==R.id.basic_btn){

            Intent newIntent=new Intent(MainActivity2.this, MainActivity.class);
            newIntent.putExtra("myValue",result2.getText().toString());
            startActivity(newIntent);
        }




        if(id==R.id.sin_btn){
            result2.setText(result2.getText()+"sin");
        }

        if(id==R.id.cos_btn){
            result2.setText(result2.getText()+"cos");
        }
        if(id==R.id.tan_btn){
            result2.setText(result2.getText()+"tan");
        }
        if(id==R.id.pi_btn){
            result2.setText(result2.getText()+"πqq                                                          ");
        }
        if(id==R.id.ln_btn){
            result2.setText(result2.getText()+"ln");
        }

        if(id==R.id.log_btn){
            result2.setText(result2.getText()+"log");
        }

        if(id==R.id.btn1by){
            result2.setText(result2.getText()+"⅟x");
        }

        if(id==R.id.e_btn){
            result2.setText(result2.getText()+"e");
        }

        if(id==R.id.ex_btn){
            result2.setText(result2.getText()+"eˣ");
        }
        if(id==R.id.e_squar){
            result2.setText(result2.getText()+"e²");
        }
        if(id == R.id.eY_btn) {
            result2.setText(result2.getText() + "eʸ");
        }
        if(id==R.id.plus_minus){
            result2.setText(result2.getText()+"+/-");
        }
        if(id==R.id.rad_btn){
            result2.setText(result2.getText()+"rad");
        }
        if(id==R.id.deg_btn){
            result2.setText(result2.getText()+"deg");
        }

        if(id==R.id.para_btn){
            result2.setText(result2.getText()+"(");
        }

        if(id==R.id.para2_btn){
            result2.setText(result2.getText()+")");
        }

        if(id==R.id.inv_btn){
            result2.setText(result2.getText()+"inv");
        }

        if(id==R.id.root_btn){
            result2.setText(result2.getText()+"√x");
        }

        if(id==R.id.mode_x) {
            result2.setText(result2.getText() + "|x|");
        }
    }
    public boolean onOptionsItemSelected(MenuItem item){
        if(item.getItemId()==R.id.basic_btnID){
            Intent newIntent=new Intent(MainActivity2.this, MainActivity.class);
            newIntent.putExtra("myValue",result2.getText().toString());
            startActivity(newIntent);

        }
        return true;
    }



}