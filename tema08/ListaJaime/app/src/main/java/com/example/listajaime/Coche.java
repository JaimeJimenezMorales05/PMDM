package com.example.listajaime;

public class Coche {
    private final String modelo;
    private final String marca;
    private final String imagen;

    public Coche(String modelo, String marca, String imagen) {
        this.modelo = modelo;
        this.marca = marca;
        this.imagen = imagen;
    }

    public String getModelo() { return modelo; }
    public String getMarca() { return marca; }
    public String getImagen() { return imagen; }
}