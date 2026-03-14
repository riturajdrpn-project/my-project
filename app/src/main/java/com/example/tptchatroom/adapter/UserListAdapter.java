package com.example.tptchatroom.adapter;


import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tptchatroom.MessageDetail;
import com.example.tptchatroom.R;
import com.example.tptchatroom.model.usermodel;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class UserListAdapter extends RecyclerView.Adapter<UserListAdapter.ViewHolder> {
    Context con;
    ArrayList<usermodel> list;
    ImageView userprofilepic;
    TextView username,userlastmsg;

    public UserListAdapter(Context context, ArrayList<usermodel>list)//instance variable
            // if wwe can't use  ArrayList<usermodel>list) we can't access data from database.
    {
        con=context;
        this.list=list;
    }

    @NonNull
    @Override
    //it is called firstly
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
    View v= LayoutInflater.from(con).inflate(R.layout.sampleuserdesign,parent,false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        usermodel user=list.get(position);
        username.setText(user.name);
        userlastmsg.setText(user.email);
        Picasso.get().load(user.profilepic).placeholder(R.drawable.bipic).into(userprofilepic);
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(con, MessageDetail.class);
                intent.putExtra("name",user.name);
                intent.putExtra("uid",user.uid);
                intent.putExtra("profilepic",user.profilepic);
            con.startActivity(intent);
            }
        });

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder{
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            userprofilepic=itemView.findViewById(R.id.userprofilepic);
            username=itemView.findViewById(R.id.username);
            userlastmsg=itemView.findViewById(R.id.userlastmsg);

        }
    }
}
