package com.example.smartdigitallibraryapplication;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.smartdigitallibraryapplication.Common.OnBoarding;
import com.example.smartdigitallibraryapplication.HelperClasses.DBHelper;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SignUpAsStudentNUM extends AppCompatActivity {

    EditText inputID, inputUsername, inputEmail, inputPassword, cfPassword;
    Button register_btn;
    ProgressDialog progressDialog;

    String str_id,username,email,password,confirm_password;
    DBHelper DB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_sign_up_as_student_n_u_m);


        inputID = findViewById(R.id.inputID);
        inputUsername = findViewById(R.id.inputUsername);
        inputEmail = findViewById(R.id.inputEmail);
        inputPassword = findViewById(R.id.inputPassword);
        cfPassword = findViewById(R.id.cfPassword);

        DB = new DBHelper(this);

//        mAuth = FirebaseAuth.getInstance();
//        mUser=mAuth.getCurrentUser();

        //progress
        progressDialog = new ProgressDialog(this);
        progressDialog.setTitle("Registration");
        progressDialog.setCanceledOnTouchOutside(false);





    register_btn = findViewById(R.id.btn_register);

        register_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                    registerUser();

            }
        });
    }

    private void registerUser() {
        str_id = inputID.getText().toString();
        username = inputUsername.getText().toString();
        email = inputEmail.getText().toString();
        password = inputPassword.getText().toString();
        confirm_password = cfPassword.getText().toString();

        if (str_id.isEmpty()) {
            inputID.setError("ID is require!");
            inputID.requestFocus();
            return;
        }
        if (checkid(str_id)){
            inputID.setError("Invalid ID");
            inputID.requestFocus();
            return;

        }
        if (username.isEmpty()) {
            inputUsername.setError("Username is require!");
            inputUsername.requestFocus();
            return;
        }
        if (email.isEmpty()) {
            inputEmail.setError("Email is require!");
            inputEmail.requestFocus();
            return;
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            inputEmail.setError("Please provide valid email!");
            inputEmail.requestFocus();
            return;
        }

        if (password.isEmpty()) {
            inputPassword.setError("Password is require!");
            inputPassword.requestFocus();
            return;
        }
        if (password.length() < 6) {
            inputPassword.setError("Password must be 6 characters!");
            inputPassword.requestFocus();
            return;
        }
        if (confirm_password.isEmpty() || !confirm_password.equals(password)) {
            cfPassword.setError("Password not match");
        }
            createAccount();


    }

    private void createAccount() {
        progressDialog.setMessage("Please wait while registration...");
        progressDialog.show();
            sendDataToDb();

    }

    private void sendDataToDb() {

        String regtime=""+System.currentTimeMillis();
        HashMap<String,Object> data=new HashMap<>();
        data.put("inputID",str_id);
        data.put("inputUsername",username);
        data.put("inputEmail",email);
        data.put("inputPassword",password);
        data.put("cfpassword",confirm_password);

        //database

            DatabaseReference reference= FirebaseDatabase.getInstance().getReference("Users");
                reference.child(email.replace(".",",")).setValue(data)
//                reference.child(str_id).setValue(data)
                        .addOnSuccessListener(new OnSuccessListener<Void>() {
                            @Override
                            public void onSuccess(Void aVoid) {
                                //db update
                                progressDialog.dismiss();
                                Toast.makeText(getApplicationContext(),"Registered Successful",Toast.LENGTH_SHORT).show();

                                //Dashboard Activity intent
                                Intent intent = new Intent(getApplicationContext(), OnBoarding.class);
                                startActivity(intent);
                                finish();
                            }
                        }).addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        progressDialog.dismiss();
                        Toast.makeText(getApplicationContext(),""+e.getMessage(),Toast.LENGTH_SHORT).show();

                    }
                });
    }

    private boolean checkid(String id) {
        Pattern p = Pattern.compile("[0-9]{9}");
        Matcher m = p.matcher(id);
        return m.matches();
    }

}


