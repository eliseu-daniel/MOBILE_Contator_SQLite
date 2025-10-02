package com.edsf.contatoracmebd.DTO;

public class Contatinho {
    int ContatinhoID;
    String Contatinho;
    String Celular;
    String Email;

    public Contatinho(String contatinho, String celular, String email) {
        Contatinho = contatinho;
        Celular = celular;
        Email = email;
    }

    public int getContatinhoID() {
        return ContatinhoID;
    }

    public void setContatinhoID(int contatinhoID) {
        ContatinhoID = contatinhoID;
    }

    public String getContatinho() {
        return Contatinho;
    }

    public void setContatinho(String contatinho) {
        Contatinho = contatinho;
    }

    public String getCelular() {
        return Celular;
    }

    public void setCelular(String celular) {
        Celular = celular;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }
}
