package com.example.tptchatroom;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;

public class MainActivity extends AppCompatActivity {
    TextView user;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        //create a progress dialog
        ProgressDialog pr=new ProgressDialog(this);
        pr.setTitle("Please wait....");
        pr.setMessage("We are creating your account....");
        //GET REFFRENCE OF ALL ELEMENT
        EditText txtname=findViewById(R.id.txtname);
        EditText txtemail=findViewById(R.id.txtemail);
        EditText txtpass=findViewById(R.id.txtpassword);
        Button btn=findViewById(R.id.btnregister);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //show the progree dialogue at activity
                pr.show();
            FirebaseAuth auth=FirebaseAuth.getInstance();
            auth.createUserWithEmailAndPassword(txtemail.getText().toString(),
                    txtpass.getText().toString()).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                @Override
                public void onComplete(@NonNull Task<AuthResult> task) {
                    if(task.isSuccessful())
                    {
                        pr.dismiss();
                        String id=task.getResult().getUser().getUid();
                        HashMap<String,String>hashMap=new HashMap<>();
                        hashMap.put("Name",txtname.getText().toString());
                        hashMap.put("Email",txtemail.getText().toString());
                        hashMap.put("Password",txtpass.getText().toString());
                        FirebaseDatabase.getInstance().getReference().child("user").child(id).setValue(hashMap);

                        Toast.makeText(MainActivity.this,"Account Created Succesfully",Toast.LENGTH_LONG).show();
                        Intent intent=new Intent(MainActivity.this,SignInActivity.class);
                        startActivity(intent);
                    }
                    else
                    {
                        Toast.makeText(MainActivity.this,task.getException().getMessage()+"Account created failed",Toast.LENGTH_LONG).show();

                    }
                }
            });

            }
        });



        user =findViewById(R.id.auser);
        user.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent in = new Intent(MainActivity.this,SignInActivity.class);
                startActivity(in);
            }
        });


    }
}
