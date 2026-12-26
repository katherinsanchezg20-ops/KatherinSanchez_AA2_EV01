package com.sgedc.dao;

import com.sgedc.conexion.ConexionBD;
import com.sgedc.modelo.Jugador;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/** Operaciones CRUD sobre la tabla jugadores. */
public class JugadorDAO {

    public void insertar(Jugador jugador) throws SQLException {
        String sql = "INSERT INTO jugadores (documento, nombres, apellidos, "
                + "fecha_nacimiento, categoria) VALUES (?, ?, ?, ?, ?)";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            asignarDatos(sentencia, jugador);
            sentencia.executeUpdate();
        }
    }

    public List<Jugador> consultarTodos() throws SQLException {
        String sql = "SELECT * FROM jugadores ORDER BY id";
        List<Jugador> jugadores = new ArrayList<>();
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {
            while (resultado.next()) {
                jugadores.add(crearJugador(resultado));
            }
        }
        return jugadores;
    }

    public Jugador consultarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM jugadores WHERE id = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, id);
            try (ResultSet resultado = sentencia.executeQuery()) {
                return resultado.next() ? crearJugador(resultado) : null;
            }
        }
    }

    public boolean actualizar(Jugador jugador) throws SQLException {
        String sql = "UPDATE jugadores SET documento = ?, nombres = ?, apellidos = ?, "
                + "fecha_nacimiento = ?, categoria = ? WHERE id = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            asignarDatos(sentencia, jugador);
            sentencia.setInt(6, jugador.getId());
            return sentencia.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM jugadores WHERE id = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, id);
            return sentencia.executeUpdate() > 0;
        }
    }

    private void asignarDatos(PreparedStatement sentencia, Jugador jugador) throws SQLException {
        sentencia.setString(1, jugador.getDocumento());
        sentencia.setString(2, jugador.getNombres());
        sentencia.setString(3, jugador.getApellidos());
        sentencia.setDate(4, Date.valueOf(jugador.getFechaNacimiento()));
        sentencia.setString(5, jugador.getCategoria());
    }

    private Jugador crearJugador(ResultSet resultado) throws SQLException {
        return new Jugador(resultado.getInt("id"), resultado.getString("documento"),
                resultado.getString("nombres"), resultado.getString("apellidos"),
                resultado.getDate("fecha_nacimiento").toLocalDate(),
                resultado.getString("categoria"));
    }
}
