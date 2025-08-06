package com.example.smartdigitallibraryapplication.HelperClasses;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    public static final String DBNAME = "Login.db";

    public DBHelper(Context context) {
        super(context,"Login.db",null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase MyDB) {
        MyDB.execSQL("create table users(id TEXT primary key, username TEXT,email TEXT,password TEXT)");

    }

    @Override
    public void onUpgrade(SQLiteDatabase MyDB, int i, int i1) {
        MyDB.execSQL("drop Table if exists users");

    }
    public Boolean insertData(String id,String username,String email,String password){
        SQLiteDatabase MyDB = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("id",id);
        contentValues.put("username",username);
        contentValues.put("email",email);
        contentValues.put("password",password);
        long result = MyDB.insert("users",null,contentValues);
        if(result==-1) return false;
        else
            return true;
    }
    public  Boolean checkid(String id){
        SQLiteDatabase MyDB = this.getWritableDatabase();
        Cursor cursor = MyDB.rawQuery("Select * from users where id=?",new String[]{id});
        if (cursor.getCount()>0)
            return true;
        else
            return false;
    }
    public Boolean checkusername(String id,String username){
        SQLiteDatabase MyDB = this.getWritableDatabase();
        Cursor cursor = MyDB.rawQuery("Select * from users where id=? and username=?",new String[]{id,username});
        if (cursor.getCount()>0)
            return true;
        else return false;
    }
    public Boolean checkemail(String id,String username,String email){
        SQLiteDatabase MyDB = this.getWritableDatabase();
        Cursor cursor = MyDB.rawQuery("Select * from users where id=? and username=? and email=?",new String[]{id,username,email});
        if (cursor.getCount()>0) return true;
        else return false;
    }
    public Boolean checkpassword(String id, String username,String email,String password){
        SQLiteDatabase MyDB = this.getWritableDatabase();
        Cursor cursor = MyDB.rawQuery("Select*from users where id=? and username=? and email=? and password=?",new String[]{id,username,email,password});
        if (cursor.getCount()>0) return true;
        else return false;
    }
}
