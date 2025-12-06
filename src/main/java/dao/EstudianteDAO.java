package dao;

import model.Estudiante;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/*
 * Author: Kevin Suasnavas
 * Fecha: 5-12-2025
 * Version: 1.0
 * Descripción: Clase DAO (Data Access Object) que maneja las operaciones CRUD
 * en la base de datos para la entidad Estudiante.
 */

public class EstudianteDAO {

    /*
     * Método privado que establece la conexión con la base de datos MySQL.
     * @return Connection objeto de conexión a la base de datos.
     * @throws SQLException si ocurre un error en la conexión.
     */

    private Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/estudiantes_db";
        String user = "root";
        String password = "";
        return DriverManager.getConnection(url, user, password);
    }

    /*
     * Método para obtener todos los estudiantes registrados en la base de datos.
     * @return List<Estudiante> lista de todos los estudiantes.
     */

    public List<Estudiante> getAll() {
        List<Estudiante> estudiantes = new ArrayList<>();
        String sql = "SELECT * FROM estudiante";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Estudiante est = new Estudiante();
                est.setCedula(rs.getString("cedula"));
                est.setNombre(rs.getString("nombre"));
                est.setCorreo(rs.getString("correo"));
                est.setEdad(rs.getInt("edad"));
                est.setActivo(rs.getBoolean("activo"));
                estudiantes.add(est);
            }
        } catch (SQLException e) {
            System.err.println("Error en getAll: " + e.getMessage());
            e.printStackTrace();
        }
        return estudiantes;
    }

    /*
     * Método para obtener un estudiante por su cédula.
     * @param cedula Parámetro que define la cédula del estudiante a buscar.
     * @return Estudiante objeto Estudiante si es encontrado, null en caso contrario.
     */

    public Estudiante getByCedula(String cedula) {
        String sql = "SELECT * FROM estudiante WHERE cedula = ?";
        Estudiante estudiante = null;

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, cedula);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    estudiante = new Estudiante();
                    estudiante.setCedula(rs.getString("cedula"));
                    estudiante.setNombre(rs.getString("nombre"));
                    estudiante.setCorreo(rs.getString("correo"));
                    estudiante.setEdad(rs.getInt("edad"));
                    estudiante.setActivo(rs.getBoolean("activo"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return estudiante;
    }

    /*
     * Método para crear un nuevo estudiante en la base de datos.
     * @param estudiante Parámetro que define el objeto Estudiante a insertar.
     * @return boolean true si la inserción fue exitosa, false en caso contrario.
     */

    public boolean create(Estudiante estudiante) {
        String sql = "INSERT INTO estudiante (cedula, nombre, correo, edad, activo) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, estudiante.getCedula());
            pstmt.setString(2, estudiante.getNombre());
            pstmt.setString(3, estudiante.getCorreo());
            pstmt.setInt(4, estudiante.getEdad());
            pstmt.setBoolean(5, true);

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error en create: " + e.getMessage());

            if (e.getMessage().contains("Duplicate entry")) {
                System.err.println("Cédula duplicada: " + estudiante.getCedula());
            }
            e.printStackTrace();
        }
        return false;
    }

    /*
     * Método para actualizar los datos de un estudiante existente.
     * @param estudiante Parámetro que define el objeto Estudiante con los datos actualizados.
     * @return boolean true si la actualización fue exitosa, false en caso contrario.
     */

    public boolean update(Estudiante estudiante) {
        String sql = "UPDATE estudiante SET nombre = ?, correo = ?, edad = ? WHERE cedula = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, estudiante.getNombre());
            pstmt.setString(2, estudiante.getCorreo());
            pstmt.setInt(3, estudiante.getEdad());
            pstmt.setString(4, estudiante.getCedula());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /*
     * Método para eliminar un estudiante por su cédula.
     * @param cedula Parámetro que define la cédula del estudiante a eliminar.
     * @return boolean true si la eliminación fue exitosa, false en caso contrario.
     */

    public boolean delete(String cedula) {
        String sql = "DELETE FROM estudiante WHERE cedula = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, cedula);

            int filasAfectadas = pstmt.executeUpdate();
            System.out.println("DELETE - Filas afectadas: " + filasAfectadas);
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error en delete: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /*
     * Método para activar o desactivar un estudiante.
     * @param cedula Parámetro que define la cédula del estudiante.
     * @param activo Parámetro que define el nuevo estado activo/inactivo.
     * @return boolean true si la operación fue exitosa, false en caso contrario.
     */

    public boolean toggleActivo(String cedula, boolean activo) {
        String sql = "UPDATE estudiante SET activo = ? WHERE cedula = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setBoolean(1, activo);
            pstmt.setString(2, cedula);

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
