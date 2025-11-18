/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cine.PeliculaSala;

import java.time.LocalDateTime;

/**
 *
 * @author User
 */
public class PeliculaSala {
    private LocalDateTime time;
    private int idSala;
    private String NombrePeli;

    public PeliculaSala(LocalDateTime time, int idSala, String NombrePeli) {
        this.time = time;
        this.idSala = idSala;
        this.NombrePeli = NombrePeli;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }

    public int getIdSala() {
        return idSala;
    }

    public void setIdSala(int idSala) {
        this.idSala = idSala;
    }

    public String getNombrePeli() {
        return NombrePeli;
    }

    public void setNombrePeli(String NombrePeli) {
        this.NombrePeli = NombrePeli;
    }

    @Override
    public String toString() {
        return "PeliculaSala{" + "time=" + time + ", idSala=" + idSala + ", NombrePeli=" + NombrePeli + '}';
    }
    
    
}
