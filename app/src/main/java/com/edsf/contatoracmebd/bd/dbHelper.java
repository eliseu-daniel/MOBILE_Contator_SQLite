package com.edsf.contatoracmebd.bd;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.database.sqlite.SQLiteOpenHelper;

public class dbHelper extends SQLiteOpenHelper {
    private static final int DB_Version = 1;

    public dbHelper(Context context){
        super(context, "Contateitor", null, DB_Version);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("create table contatinhos" + "(ContatinhoID integer primary key autoincrement, " +
                "Contatinho text not null, "+
                "Celular text not null, " +
                "Email text not null)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Log.w("Atualização de BD", "V.Antiga: " + oldVersion + " - V.Nova: " + newVersion);

        db.execSQL("drop table if exists contatinhos");

        onCreate(db);
    }
}