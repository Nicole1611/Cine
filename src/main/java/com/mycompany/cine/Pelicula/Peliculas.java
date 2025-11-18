/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cine.Pelicula;

import java.util.LinkedList;
import java.util.Queue;

public class Peliculas implements IPeliculas {

    private Queue<Pelicula> colaPeliculas = new LinkedList<>();

    @Override
    public void crear(Pelicula pelicula) {
        colaPeliculas.add(pelicula);
    }

    @Override
    public Pelicula buscarPorNombre(String nombre) {
        for (Pelicula p : colaPeliculas) {
            if (p.getNombrePeli().equalsIgnoreCase(nombre)) return p;
        }
        return null;
    }

    @Override
    public boolean actualizar(Pelicula peliculaActualizada) {
    for (Pelicula p : colaPeliculas) {
        if (p.getNombrePeli().equalsIgnoreCase(peliculaActualizada.getNombrePeli())) {
            p.setGenero(peliculaActualizada.getGenero());
            p.setPrioridad(peliculaActualizada.getPrioridad()); 
            return true;
        }
    }
    return false;
}

    @Override
    public Pelicula eliminar() {
        return colaPeliculas.remove();
    }

    @Override
    public Queue<Pelicula> listar() {
        return new LinkedList<>(colaPeliculas);
    }
}
