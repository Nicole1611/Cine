/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cine.ResevarAsiento;

import com.mycompany.cine.Cliente.Cliente;
import com.mycompany.cine.Cliente.Clientes;
import com.mycompany.cine.Sala.Sala;
import com.mycompany.cine.Sala.Salas;
import java.time.LocalDate;
import java.util.LinkedList;
import java.util.Queue;



public class ResevarAsientos implements IResevarAsientos {

    private Queue<ReservarAsiento> reservas = new LinkedList<>();
    private Clientes gestorClientes;
    private Salas gestorSalas;

    public ResevarAsientos(Clientes gestorClientes, Salas gestorSalas) {
        this.gestorClientes = gestorClientes;
        this.gestorSalas = gestorSalas;
    }

    @Override
    public void crear(ReservarAsiento reserva) {
        // Validar cliente
        boolean clienteExiste = false;
        for (Cliente c : gestorClientes.listar()) {
            if (c.getCedula().equals(reserva.getCedula())) {
                clienteExiste = true;
                break;
            }
        }
        if (!clienteExiste) {
            System.out.println("Error: el cliente no existe.");
            return;
        }

        // Validar sala
        boolean salaExiste = false;
        for (Sala s : gestorSalas.listar()) {
            if (s.getIdSala() == reserva.getIdSala()) {
                salaExiste = true;
                break;
            }
        }
        if (!salaExiste) {
            System.out.println("Error: la sala no existe.");
            return;
        }

        // Validar duplicado
        for (ReservarAsiento r : reservas) {
            if (r.getFecha().equals(reserva.getFecha()) &&
                r.getnAsiento() == reserva.getnAsiento() &&
                r.getCedula().equals(reserva.getCedula())) {
                System.out.println("Error: reserva duplicada.");
                return;
            }
        }

        reservas.add(reserva); 
    }

    @Override
    public ReservarAsiento eliminar() {
        return reservas.remove();
    }

    public boolean actualizar(ReservarAsiento reservaActualizada) {
    for (ReservarAsiento r : reservas) {
        if (r.getFecha().equals(reservaActualizada.getFecha()) &&
            r.getnAsiento() == reservaActualizada.getnAsiento() &&
            r.getCedula().equals(reservaActualizada.getCedula())) {
            r.setIdSala(reservaActualizada.getIdSala());
            // Agrega más atributos si es necesario
            return true;
        }
    }
    return false;
}

    @Override
    public Queue<ReservarAsiento> listar() {
        return new LinkedList<>(reservas);
    }
}
