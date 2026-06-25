package com.proyectomsw.database;

import com.proyectomsw.core.Proyecto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProyectoDAO {

    // 1. Método para guardar un nuevo proyecto
    public static boolean insertar(Proyecto proyecto) {
        String sql = "INSERT INTO Proyecto(nombre, descripcion) VALUES(?, ?)";

        // Sacamos la conexión del try() para que NO se cierre automáticamente aquí
        Connection conn = ConexionDB.conectar();
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) { // El Statement sí se cierra solo

            pstmt.setString(1, proyecto.getNombre());
            pstmt.setString(2, proyecto.getDescripcion());
            pstmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("❌ Error al insertar el proyecto: " + e.getMessage());
            return false;
        }
    }

    // 2. Método para obtener la lista de todos los proyectos guardados
    public static List<Proyecto> obtenerTodos() {
        List<Proyecto> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, descripcion, fecha_creacion FROM Proyecto";

        Connection conn = ConexionDB.conectar();
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Proyecto p = new Proyecto(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("descripcion"),
                        rs.getString("fecha_creacion")
                );
                lista.add(p);
            }

        } catch (SQLException e) {
            System.out.println("❌ Error al obtener los proyectos: " + e.getMessage());
        }
        return lista;
    }

    // 3. Método para eliminar un proyecto por su ID
    public static boolean eliminar(int id) {
        String sql = "DELETE FROM Proyecto WHERE id = ?";

        Connection conn = ConexionDB.conectar();
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("❌ Error al eliminar el proyecto: " + e.getMessage());
            return false;
        }
    }
}