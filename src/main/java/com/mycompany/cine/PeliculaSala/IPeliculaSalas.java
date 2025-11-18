/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.cine.PeliculaSala;

import java.util.Queue;

/**
 *
 * @author User
 */
public interface IPeliculaSalas {
    public void crear(PeliculaSala ps);
    public PeliculaSala eliminar();
    public boolean actualizar(PeliculaSala psActualizada);
    public Queue<PeliculaSala> listar();

}
