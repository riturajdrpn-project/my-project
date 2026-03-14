package com.example.tptchatroom;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import com.google.android.material.tabs.TabLayout;
import com.google.firebase.auth.FirebaseAuth;

public class ChatActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        //Lets display current id of user in action bar
        FirebaseAuth auth=FirebaseAuth.getInstance();
        String email=auth.getCurrentUser().getEmail();
        getSupportActionBar().setTitle(("Welcome,"+email));


        //bind FragmentStateAdapter to the Viewpager
        ViewPager2 view=findViewById(R.id.viewpager);

        ChatFragmentAdapter adapter=new ChatFragmentAdapter(getSupportFragmentManager(),getLifecycle());
        view.setAdapter(adapter);


        //Replace viewpager position on replace of tab
        TabLayout tab=findViewById(R.id.chattab);
        tab.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
          view.setCurrentItem(tab.getPosition());
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
                view.setCurrentItem(tab.getPosition());
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
                view.setCurrentItem(tab.getPosition());
            }
        });
        //change position of tab at change


    }

    @Override
    protected void onStart() {
        super.onStart();
        FirebaseAuth auth=FirebaseAuth.getInstance();
        if(auth.getCurrentUser()==null)
        {
            Intent i=new Intent(this,SignInActivity.class);
            startActivity(i);
        }
    }
    //lrts bind option menuu in this activity

    @Override
    public boolean onCreateOptionsMenu(@NonNull Menu menu) {
        getMenuInflater().inflate(R.menu.chatmenu,menu);
        return super.onCreateOptionsMenu(menu);
    }


    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch(item.getItemId())
        {
            case R.id.menu_setting:
                break;
            case R.id.menu_logout:
                FirebaseAuth auth=FirebaseAuth.getInstance();
                auth.signOut();
                Intent intent=new Intent(this,SignInActivity.class);
                startActivity(intent);
                break;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onBackPressed() {
        //super.onBackPressed();
        moveTaskToBack(true);
    }
}