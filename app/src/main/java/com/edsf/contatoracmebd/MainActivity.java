package com.edsf.contatoracmebd;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.edsf.contatoracmebd.DAO.ContatinhosDAO;
import com.edsf.contatoracmebd.DTO.Contatinho;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    EditText edtContatinho, edtCelular, edtEmail;

    Button btnInserir, btnLimpar;
    TextView txtContatinhos;
    private ListView lstContatinho;

    ContatinhosDAO cDao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnInserir = (Button) findViewById(R.id.btnInserir);
        btnLimpar = (Button) findViewById(R.id.btnLimpar);

        btnLimpar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                edtContatinho.setText("");
                edtCelular.setText("");
                edtEmail.setText("");
                edtContatinho.requestFocus();
            }
        }
    );

        cDao = new ContatinhosDAO(MainActivity.this);

        cDao.Abrir();
        Listar(cDao);
        cDao.Fechar();

        btnInserir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                edtContatinho = (EditText) findViewById(R.id.edtContatinho);
                edtCelular = (EditText) findViewById(R.id.edtCelular);
                edtEmail = (EditText) findViewById(R.id.edtEmail);

                Contatinho c = new Contatinho(
                        edtContatinho.getText().toString(),
                        edtCelular.getText().toString(),
                        edtEmail.getText().toString()
                );

                cDao.Abrir();

                if (cDao.Inserir(c) > 0) {
                    Listar(cDao);
                    ListarItemContatinho(cDao);
                } else {
                    Toast.makeText(MainActivity.this, "Erro ao inserir", Toast.LENGTH_LONG).show();
                }

            }
        });
    }
    public void Listar(ContatinhosDAO cDao){
        List<Contatinho> lista = cDao.ListarContatinhoS();
        txtContatinhos = (TextView) findViewById(R.id.txtContatinho);

        txtContatinhos.setText("");

        for(Contatinho c: lista){
            txtContatinhos.setText(txtContatinhos.getText().toString() + "\n" +
                    c.getContatinho() + " - " +
                    c.getCelular() + " - " +
                    c.getEmail());
        }
    }

    public void ListarItemContatinho(ContatinhosDAO cDao){
        List<Contatinho> lista = cDao.ListarContatinhoS();

        lstContatinho = (ListView) findViewById(R.id.lstContatinho);
        ContatinhoArrayAdapter adapter = new ContatinhoArrayAdapter(MainActivity.this, R.layout.activity_item_contatinho, lista);
        lstContatinho.setAdapter(adapter);

        lstContatinho.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long id) {
                Intent dados = new Intent(MainActivity.this, ItemContatinhoActivity.class);

                Contatinho contatoSelecionado = (Contatinho) adapterView.getItemAtPosition(position);
                dados.putExtra("objContatinho", String.valueOf(contatoSelecionado));
                startActivity(dados);
            }
        });

    }
}