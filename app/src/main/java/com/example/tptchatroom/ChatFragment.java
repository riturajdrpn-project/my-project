package com.example.tptchatroom;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.example.tptchatroom.adapter.UserListAdapter;
import com.example.tptchatroom.model.usermodel;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class ChatFragment extends Fragment {


    public ChatFragment() {
        // Required empty public constructor
    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
       View v= inflater.inflate(R.layout.fragment_chat, container, false);
       //lets bind the adapter in recycler view
        ArrayList<usermodel> list=new ArrayList<usermodel>();

        RecyclerView recycle=v.findViewById(R.id.userrecycle);
        UserListAdapter adapter=new UserListAdapter(getContext(),list);
        recycle.setAdapter(adapter);
        recycle.setLayoutManager(new LinearLayoutManager(getContext()));
// get current user email id
        FirebaseAuth auth= FirebaseAuth.getInstance();
        String email=auth.getCurrentUser().getEmail();

        // Lets get all record from FirebaseDatabase user Table
        FirebaseDatabase.getInstance().getReference().child("user").addValueEventListener(new ValueEventListener() {
      //Instead of user we can write our table name which we use in database.
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                list.clear();
                for (DataSnapshot user : snapshot.getChildren())
//                Log.e("Data",snapshot+"");
//                Toast.makeText(getContext(),snapshot+"Complete",Toast.LENGTH_LONG).show();
                {
                   usermodel u=new usermodel();
                   u.name=user.child("Name").getValue(String.class);
                   u.email=user.child("Email").getValue(String.class);
                   u.uid=user.getKey();
                   u.profilepic=user.child("profilepic").getValue(String.class);
                   if(!(u.email.equals(email)))
                   list.add(u);//add all user of table in array list
                }
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(getContext(), "Error occured", Toast.LENGTH_LONG).show();
            }
        });

       return v;
    }
}