package com.edsf.contatoracmebd.DAO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.edsf.contatoracmebd.DTO.Contatinho;
import com.edsf.contatoracmebd.bd.dbHelper;

import java.util.ArrayList;
import java.util.List;

public class ContatinhosDAO {

    private SQLiteDatabase db;

    private dbHelper helper;
    public ContatinhosDAO(Context context){
        helper = new dbHelper(context);
    }

    public void Abrir(){
        db = helper.getReadableDatabase();
    }
    public  void Fechar(){
        helper.close();
    }

    public  Long Inserir(Contatinho c){
        ContentValues dados = new ContentValues();
        dados.put("Contatinho", c.getContatinho());
        dados.put("Celular", c.getCelular());
        dados.put("Email", c.getEmail());

        Long sqlID = db.insert("contatinhos", null, dados);

        return sqlID;
    }

    public List<Contatinho> ListarContatinhoS(){
        List<Contatinho> lista = new ArrayList<Contatinho>();

        String campos[] = new String[]{"Contatinho", "Celular", "Email"};

        Cursor dados = db.query("contatinhos", campos, null, null, null, null, "Contatinho");

        dados.moveToFirst();

        while(!dados.isAfterLast()){
            Contatinho c = new Contatinho(
                    dados.getString(0),
                    dados.getString(1),
                    dados.getString(2)
            );

            lista.add(c);
            dados.moveToNext();
        }

        dados.close();
        return lista;
    }
}
