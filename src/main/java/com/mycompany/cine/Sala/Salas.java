/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cine.Sala;
import java.util.LinkedList;
import java.util.Queue;

public class Salas implements ISalas {

    private Queue<Sala> colaSalas = new LinkedList<>();

    @Override
    public void crear(Sala sala) {
        colaSalas.add(sala);
    }

    @Override
    public Sala buscarPorId(int id) {
        for (Sala s : colaSalas) {
            if (s.getIdSala() == id) return s;
        }
        return null;
    }

    @Override
    public boolean actualizar(Sala salaActualizada) {
    for (Sala s : colaSalas) {
        if (s.getIdSala() == salaActualizada.getIdSala()) {
            s.setCapacidad(salaActualizada.getCapacidad());
            // Si agregas más atributos, actualízalos aquí
            return true;
        }
    }
    return false;
}

    @Override
    public Sala eliminar() {
        return colaSalas.remove();
    }

    @Override
    public Queue<Sala> listar() {
        return new LinkedList<>(colaSalas);
    }
}
