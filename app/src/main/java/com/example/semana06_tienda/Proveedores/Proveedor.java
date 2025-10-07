package com.example.semana06_tienda.Proveedores;

public class Proveedor {
    private int id;
    private String nom;
    private String ruc;
    private String cel;
    private String email;
    private String dir;

    public Proveedor() {
    }

    public Proveedor(int id, String nom, String ruc, String cel, String email, String dir) {
        this.id = id;
        this.nom = nom;
        this.ruc = ruc;
        this.cel = cel;
        this.email = email;
        this.dir = dir;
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

    public String getRuc() {
        return ruc;
    }

    public void setRuc(String ruc) {
        this.ruc = ruc;
    }

    public String getCel() {
        return cel;
    }

    public void setCel(String cel) {
        this.cel = cel;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDir() {
        return dir;
    }

    public void setDir(String dir) {
        this.dir = dir;
    }
}
