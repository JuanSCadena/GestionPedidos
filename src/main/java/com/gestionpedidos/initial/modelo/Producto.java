package com.gestionpedidos.initial.modelo;

public class Producto {
    private int x;
    private String y;
    private double z;

    public Producto(int x, String y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public int getX() { return x; }
    public void setX(int x) { this.x = x; }
    public String getY() { return y; }
    public void setY(String y) { this.y = y; }
    public double getZ() { return z; }
    public void setZ(double z) { this.z = z; }
}
