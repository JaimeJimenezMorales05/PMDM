package com.example.listajaime;

public class Coche {
    private final int id;
    private final String modelo;
    private final String marca;
    private final String imagen;

    public Coche(int id, String modelo, String marca, String imagen) {
        this.id = id;
        this.modelo = modelo;
        this.marca = marca;
        this.imagen = imagen;
    }

    public int getId() { return id; }
    public String getModelo() { return modelo; }
    public String getMarca() { return marca; }
    public String getImagen() { return imagen; }
}