/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cine.PeliculaSala;

import com.mycompany.cine.Pelicula.Pelicula;
import com.mycompany.cine.Pelicula.Peliculas;
import com.mycompany.cine.Sala.Sala;
import com.mycompany.cine.Sala.Salas;
import java.util.Queue;
import java.util.LinkedList;


public class PeliculaSalas implements IPeliculaSalas{

    private Queue<PeliculaSala> asignaciones = new LinkedList<>();
    private Salas gestorSalas;
    private Peliculas gestorPeliculas;

    public PeliculaSalas(Salas gestorSalas, Peliculas gestorPeliculas) {
        this.gestorSalas = gestorSalas;
        this.gestorPeliculas = gestorPeliculas;
    }

    public void crear(PeliculaSala ps) {
        // Validar sala
        boolean salaExiste = false;
        for (Sala s : gestorSalas.listar()) {
            if (s.getIdSala() == ps.getIdSala()) {
                salaExiste = true;
                break;
            }
        }
        if (!salaExiste) {
            System.out.println("Error: la sala no existe.");
            return;
        }

        boolean peliExiste = false;
        for (Pelicula p : gestorPeliculas.listar()) {
            if (p.getNombrePeli().equalsIgnoreCase(ps.getNombrePeli())) {
                peliExiste = true;
                break;
            }
        }
        if (!peliExiste) {
            System.out.println("Error: la película no existe.");
            return;
        }

        asignaciones.add(ps);
    }

    public PeliculaSala eliminar() {
        return asignaciones.remove();
    }
    
    public boolean actualizar(PeliculaSala psActualizada) {
    for (PeliculaSala ps : asignaciones) {
        if (ps.getIdSala() == psActualizada.getIdSala() &&
            ps.getNombrePeli().equalsIgnoreCase(psActualizada.getNombrePeli())) {
            return true;
        }
    }
    return false;
}

    public Queue<PeliculaSala> listar() {
        return new LinkedList<>(asignaciones);
    }
}
