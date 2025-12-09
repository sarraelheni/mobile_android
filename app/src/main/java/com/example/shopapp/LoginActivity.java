package com.example.shopapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.shopapp.AdminActivity;
import com.example.shopapp.CustomerActivity;
import com.example.shopapp.R;
import com.example.shopapp.model.User;

import java.util.ArrayList;
import java.util.List;

public class LoginActivity extends AppCompatActivity {

    private EditText emailInput, passwordInput;
    private Button btnLogin, btnGuest;
    private TextView btnSignup, forgotPassword;

    private List<User> users;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Récupération des composants
        emailInput = findViewById(R.id.emailInput);
        passwordInput = findViewById(R.id.passwordInput);
        btnLogin = findViewById(R.id.btnLogin);
        btnGuest = findViewById(R.id.btnGuest);
        btnSignup = findViewById(R.id.btnSignup);
        forgotPassword = findViewById(R.id.forgotPassword);

        // Initialiser les utilisateurs
        initUsers();

        // Actions
        btnLogin.setOnClickListener(v -> checkLogin());

        btnGuest.setOnClickListener(v -> {
            // Continuer en tant qu'invité → CustomerActivity
            startActivity(new Intent(LoginActivity.this, CustomerActivity.class));
        });

        btnSignup.setOnClickListener(v -> {
            Toast.makeText(this, "Redirection vers l'inscription (à implémenter)", Toast.LENGTH_SHORT).show();
        });

        forgotPassword.setOnClickListener(v -> {
            Toast.makeText(this, "Mot de passe oublié (à implémenter)", Toast.LENGTH_SHORT).show();
        });
    }

    private void initUsers() {
        users = new ArrayList<>();
        users.add(new User(1, "Admin", "User", "admin@example.com", "admin123", User.ROLE_ADMIN));
        users.add(new User(2, "Sarra", "Elhani", "client@example.com", "client123", User.ROLE_CUSTOMER));
    }

    private void checkLogin() {
        String email = emailInput.getText().toString().trim();
        String password = passwordInput.getText().toString().trim();

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
            return;
        }

        User matchedUser = null;
        for (User user : users) {
            if (user.getEmail().equalsIgnoreCase(email) && user.getPassword().equals(password)) {
                matchedUser = user;
                break;
            }
        }

        if (matchedUser != null) {
            if (matchedUser.isAdmin()) {
                startActivity(new Intent(LoginActivity.this, AdminActivity.class));
            } else {
                startActivity(new Intent(LoginActivity.this, CustomerActivity.class));
            }
            finish();
        } else {
            Toast.makeText(this, "Email ou mot de passe incorrect", Toast.LENGTH_SHORT).show();
        }
    }
}
