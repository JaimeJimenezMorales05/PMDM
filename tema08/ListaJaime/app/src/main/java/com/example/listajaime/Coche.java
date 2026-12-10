package com.example.listajaime;

public class Coche {
    private final String modelo;
    private final String marca;
    private final int imagen;

    public Coche(String modelo, String marca, int imagen) {
        this.modelo = modelo;
        this.marca = marca;
        this.imagen = imagen;
    }

    public String getModelo() { return modelo; }
    public String getMarca() { return marca; }
    public int getImagen() { return imagen; }
}