package com.example.semana06_tienda.Clientes;

public class Cliente {
    private int id;
    private String nom;
    private String ap;
    private String am;
    private String dni;
    private String cor;
    private String cel;
    private String dir;
    private String user;
    private String pass;

    public Cliente(int id, String nom, String ap, String am, String dni, String cor, String cel, String dir, String user, String pass) {
        this.id = id;
        this.nom = nom;
        this.ap = ap;
        this.am = am;
        this.dni = dni;
        this.cor = cor;
        this.cel = cel;
        this.dir = dir;
        this.user = user;
        this.pass = pass;
    }

    public Cliente() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getAp() {
        return ap;
    }

    public void setAp(String ap) {
        this.ap = ap;
    }

    public String getAm() {
        return am;
    }

    public void setAm(String am) {
        this.am = am;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getCel() {
        return cel;
    }

    public void setCel(String cel) {
        this.cel = cel;
    }

    public String getDir() {
        return dir;
    }

    public void setDir(String dir) {
        this.dir = dir;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }
}
