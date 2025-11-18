/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cine.Controladores;

import com.mycompany.cine.Cliente.Cliente;
import com.mycompany.cine.Cliente.Clientes;

/**
 *
 * @author User
 */
public class ControladorClientes {
    private Clientes daoC = new Clientes();

    public void crearCliente(String cedula, String nombre, int edad) {
        daoC.crear(new Cliente(cedula, nombre, edad));
    }

    public Cliente buscarCliente(String cedula) {
        return daoC.buscarPorCedula(cedula);
    }

    public boolean actualizarCliente(String cedula, String nombre, int edad) {
        return daoC.actualizar(new Cliente(cedula, nombre, edad));
    }

    public Cliente eliminarCliente() {
        return daoC.eliminar();
    }

    public void listarClientes() {
        for (Cliente c : daoC.listar()) {
            System.out.println(c.getCedula() + " - " + c.getNombre() + " - Edad: " + c.getEdad());
        }
    }

    public Clientes getDaoC() {
        return daoC;
    }
    
    
    }
