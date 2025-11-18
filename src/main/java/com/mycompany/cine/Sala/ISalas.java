/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.cine.Sala;

import java.util.Queue;

/**
 *
 * @author User
 */
public interface ISalas {
    public void crear(Sala sala);
    public Sala buscarPorId(int id);
    public boolean actualizar(Sala salaActualizada);
    public Sala eliminar();
    public Queue<Sala> listar();
}
