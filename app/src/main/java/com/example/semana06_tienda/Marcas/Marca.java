package com.example.semana06_tienda.Marcas;

public class Marca {
    private int id;
    private String Nom;
    private String col;

    public String getCol() {
        return col;
    }

    public void setCol(String col) {
        this.col = col;
    }

    public String getNom() {
        return Nom;
    }

    public void setNom(String nom) {
        Nom = nom;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Marca(int id, String nom, String col) {
        this.id = id;
        this.Nom= nom;
        this.col = col;
    }

    public Marca() {
    }
    @Override
    public String toString() {
        return Nom; // o el campo que quieras mostrar en el Spinner
    }


}
