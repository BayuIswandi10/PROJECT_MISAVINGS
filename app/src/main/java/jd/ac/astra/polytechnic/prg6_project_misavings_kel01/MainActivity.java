package jd.ac.astra.polytechnic.prg6_project_misavings_kel01;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

import db.DbHelper;
import model.User;

public class MainActivity extends AppCompatActivity {

    private DbHelper dbHelper;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login);

        dbHelper = new DbHelper(this);
        sessionManager = new SessionManager(this);

        Button buttonSignIn = findViewById(R.id.btnlogin);
        buttonSignIn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                EditText editTextUsername = findViewById(R.id.username);
                EditText editTextPassword = findViewById(R.id.password);

                String inputUsername = editTextUsername.getText().toString().trim();
                String inputPassword = editTextPassword.getText().toString().trim();

                if (isValidUser(inputUsername, inputPassword)) {
                    // Ambil user_id dari database untuk disimpan dalam session
                    User user = dbHelper.getUserByUsername(inputUsername);
                    sessionManager.createLoginSession(user.getUserId());

                    Intent intent = new Intent(MainActivity.this, DashActivity.class);
                    startActivity(intent);
                } else {
                    Toast.makeText(MainActivity.this, "Username atau password salah", Toast.LENGTH_SHORT).show();
                }
            }
        });

        TextView daftar = findViewById(R.id.signuptext);
        daftar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, DataUser.class);
                startActivity(intent);
            }
        });
    }

    private boolean isValidUser(String username, String password) {
        ArrayList<User> users = dbHelper.getUsernamePassword();

        for (User user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                return true;
            }
        }
        return false;
    }
}