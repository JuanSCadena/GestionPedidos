package com.gestionpedidos.initial.modelo;

public class Cliente {
    private int id;
    private String n;
    private String e;
    private String t;

    public Cliente(int id, String n, String e, String t) {
        this.id = id;
        this.n = n;
        this.e = e;
        this.t = t;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getN() { return n; }
    public void setN(String n) { this.n = n; }
    public String getE() { return e; }
    public void setE(String e) { this.e = e; }
    public String getT() { return t; }
    public void setT(String t) { this.t = t; }
}
