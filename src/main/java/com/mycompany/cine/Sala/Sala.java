/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cine.Sala;

/**
 *
 * @author User
 */
public class Sala {
    private int idSala;
    private int capacidad;

    public Sala(int idSala, int capacidad) {
        this.idSala = idSala;
        this.capacidad = capacidad;
    }

    public int getIdSala() {
        return idSala;
    }

    public void setIdSala(int idSala) {
        this.idSala = idSala;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    @Override
    public String toString() {
        return "Sala{" + "idSala=" + idSala + ", capacidad=" + capacidad + '}';
    }
    
    
}
