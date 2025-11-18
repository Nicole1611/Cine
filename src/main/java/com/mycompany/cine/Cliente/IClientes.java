/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.cine.Cliente;

import java.util.Queue;

/**
 *
 * @author User
 */
public interface IClientes {
    public void crear(Cliente cliente);
    public Cliente buscarPorCedula(String cedula);
    public boolean actualizar(Cliente clienteActualizado);
    public Cliente eliminar();
    public Queue<Cliente> listar();
}
