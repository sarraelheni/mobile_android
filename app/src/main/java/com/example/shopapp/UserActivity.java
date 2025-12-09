package com.example.shopapp;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.shopapp.R;
import com.example.shopapp.model.User;

import java.util.ArrayList;
import java.util.List;

public class UserActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private UserAdapter adapter;
    private List<User> userList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user);

        recyclerView = findViewById(R.id.usersRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Liste d'exemple
        userList = new ArrayList<>();
        userList.add(new User(1, "Admin", "User", "admin@example.com", "admin123", User.ROLE_ADMIN));
        userList.add(new User(2, "Sarra", "Elhani", "client@example.com", "client123", User.ROLE_CUSTOMER));

        adapter = new UserAdapter(userList);
        recyclerView.setAdapter(adapter);
    }
}
