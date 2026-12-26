package com.sgedc.app;

import com.sgedc.dao.JugadorDAO;
import com.sgedc.modelo.Jugador;
import java.sql.SQLException;
import java.time.LocalDate;

/** Prueba las cuatro operaciones del CRUD. */
public class PruebaCrud {
    public static void main(String[] args) {
        JugadorDAO jugadorDao = new JugadorDAO();
        String documento = "PRUEBA" + System.currentTimeMillis() % 100000;
        LocalDate fecha = LocalDate.of(2015, 3, 10);
        try {
            jugadorDao.insertar(new Jugador(0, documento, "Ana", "Prueba", fecha, "Infantil"));
            System.out.println("1. INSERTAR: correcto");

            System.out.println("2. CONSULTAR:");
            int idNuevo = 0;
            for (Jugador jugador : jugadorDao.consultarTodos()) {
                System.out.println(jugador);
                if (jugador.getDocumento().equals(documento)) {
                    idNuevo = jugador.getId();
                }
            }

            jugadorDao.actualizar(new Jugador(idNuevo, documento, "Ana María", "Prueba", fecha, "Juvenil"));
            System.out.println("3. ACTUALIZAR: " + jugadorDao.consultarPorId(idNuevo));

            System.out.println("4. ELIMINAR: " + jugadorDao.eliminar(idNuevo));
        } catch (SQLException e) {
            System.out.println("Error de base de datos: " + e.getMessage());
        }
    }
}
