/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.cine.ResevarAsiento;

import java.util.Queue;

/**
 *
 * @author User
 */
public interface IResevarAsientos {
    public void crear(ReservarAsiento reserva);
    public ReservarAsiento eliminar();
    public boolean actualizar(ReservarAsiento reservaActualizada);
    public Queue<ReservarAsiento> listar();
}
