package model;

import java.util.ArrayList;

public class Mascota {

    //Atributos

    private String nombre;
    private String numeroIdentificacion;
    private String especie;
    private String raza;
    private byte edad;
    private String color;
    private double peso;
    private Veterinaria ownedByVeterinaria;
    private ArrayList<String> listaEnfermedades;
    private ArrayList<Mascota> listaMascotas;


    //Constructor

    public Mascota(String nombre, String numeroIdentificacion, String especie, String raza, byte edad, String color, double peso) {
        this.nombre = nombre;
        this.numeroIdentificacion = numeroIdentificacion;
        this.especie = especie;
        this.raza = raza;
        this.edad = edad;
        this.color = color;
        this.peso = peso;
        this.listaMascotas = new ArrayList<>();
        this.listaEnfermedades = new ArrayList<>();
    }



    //Getters

    public String getNombre() {
        return nombre;
    }

    public byte getEdad() {
        return edad;
    }

    public String getNumeroIdentificacion() {
        return numeroIdentificacion;
    }

    public String getEspecie() {
        return especie;
    }

    public String getRaza() {
        return raza;
    }

    public String getColor() {
        return color;
    }

    public double getPeso() {
        return peso;
    }

    public ArrayList<String> getListaEnfermedades() {
        return listaEnfermedades;
    }

    public ArrayList<Mascota> getListaMascotas() {
        return listaMascotas;
    }


    //Setters


    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEdad(byte edad) {
        this.edad = edad;
    }

    public void setNumeroIdentificacion(String numeroIdentificacion) {
        this.numeroIdentificacion = numeroIdentificacion;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public void setListaEnfermedades(ArrayList<String> listaEnfermedades) {
        this.listaEnfermedades = listaEnfermedades;
    }

    public void setListaMascotas(ArrayList<Mascota> listaMascotas) {
        this.listaMascotas = listaMascotas;
    }

    @Override
    public String toString() {
        return "Mascota{" +
                "nombre='" + nombre + '\'' +
                ", numeroIdentificacion='" + numeroIdentificacion + '\'' +
                ", especie='" + especie + '\'' +
                ", raza='" + raza + '\'' +
                ", edad=" + edad +
                ", color='" + color + '\'' +
                ", peso=" + peso +
                ", listaEnfermedades=" + listaEnfermedades +
                '}';
    }
}
