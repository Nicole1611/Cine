/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cine.Pelicula;

import java.util.Queue;

/**
 *
 * @author User
 */
public interface IPeliculas {
    public void crear(Pelicula pelicula);
    public Pelicula buscarPorNombre(String nombre);
    public boolean actualizar(Pelicula peliculaActualizada);
    public Pelicula eliminar();
    public Queue<Pelicula> listar();
}
