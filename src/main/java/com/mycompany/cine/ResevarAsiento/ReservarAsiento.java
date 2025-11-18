/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cine.ResevarAsiento;

import java.time.LocalDate;

/**
 *
 * @author User
 */
public class ReservarAsiento {
    private LocalDate fecha;
    private int nAsiento;
    private String cedula;
    private int idSala;

    public ReservarAsiento(LocalDate fecha, int nAsiento, String cedula, int idSala) {
        this.fecha = fecha;
        this.nAsiento = nAsiento;
        this.cedula = cedula;
        this.idSala = idSala;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public int getnAsiento() {
        return nAsiento;
    }

    public void setnAsiento(int nAsiento) {
        this.nAsiento = nAsiento;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public int getIdSala() {
        return idSala;
    }

    public void setIdSala(int idSala) {
        this.idSala = idSala;
    }

    @Override
    public String toString() {
        return "reservarAsiento{" + "fecha=" + fecha + ", nAsiento=" + nAsiento + ", cedula=" + cedula + ", idSala=" + idSala + '}';
    }
    
    
}
