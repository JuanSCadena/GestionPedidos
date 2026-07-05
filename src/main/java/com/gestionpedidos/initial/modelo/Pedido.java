package com.gestionpedidos.initial.modelo;

import java.util.List;

public class Pedido {
    private int id;
    private int c;
    private List<Producto> p;
    private String est;
    private double t;

    public Pedido(int id, int c, List<Producto> p, String est, double t) {
        this.id = id;
        this.c = c;
        this.p = p;
        this.est = est;
        this.t = t;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getC() { return c; }
    public void setC(int c) { this.c = c; }
    public List<Producto> getP() { return p; }
    public void setP(List<Producto> p) { this.p = p; }
    public String getEst() { return est; }
    public void setEst(String est) { this.est = est; }
    public double getT() { return t; }
    public void setT(double t) { this.t = t; }
}
