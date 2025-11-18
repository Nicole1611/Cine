package com.mycompany.cine;

import com.mycompany.cine.Controladores.ControladorClientes;
import com.mycompany.cine.Cliente.Cliente;
import com.mycompany.cine.Controladores.ControladorClientes;
import com.mycompany.cine.Pelicula.Genero;
import com.mycompany.cine.Sala.Sala;
import com.mycompany.cine.Sala.Salas;
import com.mycompany.cine.Pelicula.Pelicula;
import com.mycompany.cine.Pelicula.Peliculas;
import com.mycompany.cine.PeliculaSala.PeliculaSala;
import com.mycompany.cine.PeliculaSala.PeliculaSalas;
import com.mycompany.cine.ResevarAsiento.ReservarAsiento;
import com.mycompany.cine.ResevarAsiento.ResevarAsientos;


import java.time.LocalDate;
import java.time.LocalDateTime;

public class Cine {

    public static void main(String[] args) {

        // =================== CLIENTES ===================
        ControladorClientes cc = new ControladorClientes();
        cc.crearCliente("0102030405", "Juan Perez", 22);
        cc.crearCliente("2250280870", "Carolina Valladolid", 19);
        cc.crearCliente("2250180862", "Alexis Vargas", 23);

        System.out.println("=== CLIENTES REGISTRADOS ===");
        cc.listarClientes();

        System.out.println("\nBuscando cedula 2250180862");
        Cliente encontrado = cc.buscarCliente("2250180862");
        if (encontrado != null) {
        System.out.println(encontrado); // Llama automáticamente a toString()
        } else {
        System.out.println("Cliente no encontrado");
        }

        System.out.println("\nActualizando cedula 0102030405");
        cc.actualizarCliente("0102030405", "Juan Paredes", 25);

        System.out.println("\nEliminado"+     cc.eliminarCliente());

        System.out.println("\n=== CLIENTES FINALES ===");
        cc.listarClientes();

        // =================== SALAS ===================
        Salas daoSalas = new Salas();
        daoSalas.crear(new Sala(1, 40));
        daoSalas.crear(new Sala(2, 25));

        System.out.println("\n=== SALAS REGISTRADAS ===");
        for (Sala s : daoSalas.listar()) {
            System.out.println(s);
        }

        daoSalas.eliminar(); // elimina la primera sala (FIFO)

        System.out.println("\n=== SALAS FINALES ===");
        for (Sala s : daoSalas.listar()) {
            System.out.println(s);
        }

        // =================== PELÍCULAS ===================
        Peliculas daoPeliculas = new Peliculas();
        daoPeliculas.crear(new Pelicula("Avengers", "19", Genero.TERROR));
        daoPeliculas.crear(new Pelicula("ScoobyDoo", "13", Genero.COMEDIA));
        daoPeliculas.crear(new Pelicula("Pitufos", "16", Genero.ROMANCE));
        System.out.println("\n=== PELICULAS REGISTRADAS ===");
        for (Pelicula p : daoPeliculas.listar()) {
            System.out.println(p);
        }

        daoPeliculas.eliminar(); // elimina la primera película (FIFO)

        System.out.println("\n=== PELICULAS FINALES ===");
        for (Pelicula p : daoPeliculas.listar()) {
            System.out.println(p);
        }

        // =================== RESERVAS ===================
        ResevarAsientos daoReservas = new ResevarAsientos(cc.getDaoC(), daoSalas);
        daoReservas.crear(new ReservarAsiento(LocalDate.of(2025, 11, 17), 5, "2250180862", 2));
        daoReservas.crear(new ReservarAsiento(LocalDate.of(2025, 11, 17), 6, "2250280870", 2));

        System.out.println("\n=== RESERVAS ===");
        for (ReservarAsiento r : daoReservas.listar()) {
            System.out.println(r);
        }

        daoReservas.eliminar(); // elimina la primera reserva (FIFO)

        System.out.println("\n=== RESERVAS RESTANTES ===");
        for (ReservarAsiento r : daoReservas.listar()) {
            System.out.println(r);
        }

        // =================== PELÍCULA POR SALA ===================
        PeliculaSalas daoPeliculasSalas = new PeliculaSalas(daoSalas, daoPeliculas);
        daoPeliculasSalas.crear(new PeliculaSala(LocalDateTime.of(2025, 11, 17, 19, 0), 2, "ScoobyDoo"));
        daoPeliculasSalas.crear(new PeliculaSala(LocalDateTime.of(2025, 11, 17, 21, 0), 2, "Pitufos"));



        System.out.println("\n=== PELICULA POR SALA ===");
        for (PeliculaSala ps : daoPeliculasSalas.listar()) {
            System.out.println(ps);
        }

        daoPeliculasSalas.eliminar(); // elimina la primera asignación (FIFO)

        System.out.println("\n=== ASIGNACIONES RESTANTES ===");
        for (PeliculaSala ps : daoPeliculasSalas.listar()) {
            System.out.println(ps);
        }
    }
}
