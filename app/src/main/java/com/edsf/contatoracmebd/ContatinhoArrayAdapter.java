package com.edsf.contatoracmebd;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.edsf.contatoracmebd.DTO.Contatinho;

import java.util.List;

public class ContatinhoArrayAdapter extends ArrayAdapter<Contatinho> {
    private  int layout;
    private LayoutInflater layoutInflater;

    public ContatinhoArrayAdapter(Activity activity, int layout, List<Contatinho> dados){
        super(activity, layout, dados);
        layoutInflater = (LayoutInflater) activity.getSystemService((Context.LAYOUT_INFLATER_SERVICE));
        this.layout = layout;
    }

    public View getView(int posicao, View linha, ViewGroup parent){
        ViewHolder viewHolder;

        if(linha == null){
            //Criar nova linha
            linha = layoutInflater.inflate(layout, null);
            viewHolder = new ViewHolder();

            viewHolder.txtNome = linha.findViewById(R.id.txtNome);
            viewHolder.txtCelular = linha.findViewById(R.id.txtCelular);
            viewHolder.txtEmail = linha.findViewById(R.id.txtEmail);
            linha.setTag(viewHolder);
        }else{
            viewHolder = (ViewHolder) linha.getTag();
        }

        Contatinho contato = getItem(posicao);

        viewHolder.txtNome.setText(contato.getContatinho());
        viewHolder.txtCelular.setText(contato.getCelular());

        return linha;
    }

    class ViewHolder {
        TextView txtNome;
        TextView txtCelular;
        TextView txtEmail;
    }
}
