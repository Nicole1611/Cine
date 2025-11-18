/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cine.Pelicula;

/**
 *
 * @author User
 */
public class Pelicula {
    private String nombrePeli;
    private String prioridad;
    private Genero genero;

    public Pelicula(String NombrePeli, String prioridad, Genero genero) {
        this.nombrePeli = NombrePeli;
        this.prioridad = prioridad;
        this.genero = genero;
    }

    public String getNombrePeli() {
        return nombrePeli;
    }

    public void setNombrePeli(String NombrePeli) {
        this.nombrePeli = NombrePeli;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    @Override
    public String toString() {
        return "Pelicula{" + "Nombre de Pelicula=" + nombrePeli + ", prioridad=" + prioridad + ", genero=" + genero + '}';
    }
    
    
}
