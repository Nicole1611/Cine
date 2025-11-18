
package com.mycompany.cine.Cliente;

import java.util.LinkedList;
import java.util.Queue;

public class Clientes implements IClientes {

    private Queue<Cliente> colaClientes = new LinkedList<>();

    @Override
    public void crear(Cliente cliente) {
        colaClientes.add(cliente); 
    }

    @Override
    public Cliente buscarPorCedula(String cedula) {
        for (Cliente c : colaClientes) {
            if (c.getCedula().equalsIgnoreCase(cedula)) {
                return c;
            }
        }
        return null;
    }

    @Override
    public boolean actualizar(Cliente clienteActualizado) {
    for (Cliente c : colaClientes) {
        if (c.getCedula().equalsIgnoreCase(clienteActualizado.getCedula())) {
            c.setNombre(clienteActualizado.getNombre());
            c.setEdad(clienteActualizado.getEdad());
            return true;
        }
    }
    return false;
}

    @Override
    public Cliente eliminar() {
        return colaClientes.remove(); 
    }

    @Override
    public Queue<Cliente> listar() {
        return new LinkedList<>(colaClientes);
    }
}
