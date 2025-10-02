package com.edsf.contatoracmebd;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.edsf.contatoracmebd.DTO.Contatinho;

public class ItemContatinhoActivity extends AppCompatActivity {

    EditText txtNome, txtCelular, txtEmail;
    Button btnAtualizar, btnVoltar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_item_contatinho);

        txtNome = (EditText) findViewById(R.id.txtNome);
        txtCelular = (EditText) findViewById(R.id.txtCelular);
        txtEmail = (EditText) findViewById(R.id.txtEmail);

        btnAtualizar = (Button) findViewById(R.id.btnAtualizar);
        btnVoltar = (Button) findViewById(R.id.btnVoltar);

        Intent receberDados = getIntent();
        if(receberDados.hasExtra("objContatinho")){
            Contatinho contato = (Contatinho) receberDados.getSerializableExtra("objContatinho");
            txtNome.setText(String.valueOf(contato.getContatinho()));
            txtCelular.setText(String.valueOf(contato.getCelular()));
            txtEmail.setText(String.valueOf(contato.getEmail()));
        }

        btnVoltar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent voltar = new Intent(ItemContatinhoActivity.this, MainActivity.class);
                startActivity(voltar);
                ItemContatinhoActivity.this.finish();
            }
        });

        btnAtualizar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });

    }
}