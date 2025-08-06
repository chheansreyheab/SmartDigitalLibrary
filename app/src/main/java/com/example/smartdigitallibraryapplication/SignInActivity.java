package com.example.smartdigitallibraryapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.smartdigitallibraryapplication.HelperClasses.DBHelper;
import com.example.smartdigitallibraryapplication.User.UserHomePage;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class SignInActivity extends AppCompatActivity {


    EditText inputEmail,inputPassword;
    Button sign_in;
    TextView register, forgotPassword;
    String email,password;
    DBHelper DB;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_sign_in);


        forgotPassword = findViewById(R.id.forgot_password);
        register = findViewById(R.id.txt_register);
        inputEmail = findViewById(R.id.inputEmail);
        inputPassword = findViewById(R.id.inputPassword);
        sign_in = findViewById(R.id.btn_login);
        DB = new DBHelper(this);

        forgotPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SignInActivity.this,ForgetPassword.class);
                startActivity(intent);
            }
        });

        register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SignInActivity.this,ChooseTypeAccountActivity.class);
                startActivity(intent);
                finish();
            }
        });

        sign_in.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Validation();
            }
        });
    }

    private void Validation() {
        email=inputEmail.getText().toString();
        password=inputPassword.getText().toString();

        if(email.isEmpty()){
            inputEmail.setError("Please input email");
            inputEmail.requestFocus();
        }if(password.isEmpty()){
            inputPassword.setError("Please input your password");
            inputPassword.requestFocus();
            return;
        }
        checkFormDB();
    }

    private void checkFormDB() {
        DatabaseReference reference = FirebaseDatabase.getInstance().getReference("Users");
        reference.child(email.replace(".",","))
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        if(snapshot.exists()){
                            String db_pass = snapshot.child("inputPassword").getValue(String.class);
                            if(password.equals(db_pass)){
                                Intent intent = new Intent(getApplicationContext(), UserHomePage.class);
                                intent.putExtra("email",email);
                                Toast.makeText(SignInActivity.this,"Login Successful",Toast.LENGTH_SHORT).show();
                                startActivity(intent);
                                finish();
                            }else{
                                Toast.makeText(getApplicationContext(),"Password incorrect",Toast.LENGTH_SHORT).show();
                            }
                        }else{
                            Toast.makeText(getApplicationContext(),"Email not found!",Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });
    }
//    private void checkCredentials() {
////        int id = inputID.getText().toString();
//
//        String email = inputEmail.getText().toString();
//        String password = inputPassword.getText().toString();
//
//        if(email.isEmpty()){
//            inputEmail.setError("Email is not valid");
//            inputEmail.requestFocus();
//        }
//        else  if(password.isEmpty()){
//            inputPassword.setError("Password must be 6 characters");
//            inputPassword.requestFocus();
//            return;
//        }
//
//        checkFormDb();
//    }

//    private void checkFormDb() {
//        DatabaseReference reference = FirebaseDatabase.getInstance().getReference("Users");
//        reference.child(email)
//                .addListenerForSingleValueEvent(new ValueEventListener() {
//                    @Override
//                    public void onDataChange(@NonNull DataSnapshot snapshot) {
//                        if(snapshot.exists()){
//                            String dp_pass= snapshot.child("password").getValue(String.class);
//                            if(password.equals(dp_pass)){
//                                Intent intent = new Intent(getApplicationContext(), OnBoarding.class);
//                                intent.putExtra("email",email);
//                                Toast.makeText(SignInActivity.this,"Login Successful",Toast.LENGTH_SHORT).show();
//                                startActivity(intent);
//                                fileList();
//                            }
//                            else {
//                                Toast.makeText(getApplicationContext(),"Password incorrect",Toast.LENGTH_SHORT).show();
//                            }
//                        }else{
//                            Toast.makeText(SignInActivity.this,"Email not found!",Toast.LENGTH_SHORT).show();
//                        }
//                    }
//
//                    @Override
//                    public void onCancelled(@NonNull DatabaseError error) {
//
//                    }
//                });
//    }


}