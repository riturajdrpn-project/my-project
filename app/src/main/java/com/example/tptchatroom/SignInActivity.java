package com.example.tptchatroom;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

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

public class SignInActivity extends AppCompatActivity {
    EditText txtemail,txtpass;
    Button btn;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_in);
        //get refrence off all number
        EditText txtemail=findViewById(R.id.txtemail);
        TextView user=findViewById(R.id.Nuser);
        EditText txtpass=findViewById(R.id.txtpass);
        Button btnsignin=findViewById(R.id.btnsignin);
        //create onclickListneer of button signin
        btnsignin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                FirebaseAuth auth=FirebaseAuth.getInstance();
                auth.signInWithEmailAndPassword(txtemail.getText().toString(),
                txtpass.getText().toString()).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if(task.isSuccessful())
                        {
                            Toast.makeText(SignInActivity.this,"Welcome into the Message corner of Chit Chat",Toast.LENGTH_LONG).show();
                            Intent intent=new Intent(SignInActivity.this,ChatActivity.class);
                            startActivity(intent);
                        }
                        else
                        {
                            Toast.makeText(SignInActivity.this,task.getException().getMessage()+"",Toast.LENGTH_LONG).show();
                        }
                    }
                });


            }
        });



        user.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent in = new Intent(SignInActivity.this,MainActivity.class);
                startActivity(in);
            }
        });

    }

    @Override
    protected void onStart() {
        super.onStart();
        FirebaseAuth auth=FirebaseAuth.getInstance();
        if(auth.getCurrentUser()!=null)
        {
            Intent intent=new Intent(this,ChatActivity.class);
            startActivity(intent);
        }
    }
}