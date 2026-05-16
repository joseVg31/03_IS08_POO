package vallegrande.edu.pe.gestion_de_estudiantes.Dao;
// Implementacion del registro de estudiantes en BD

import vallegrande.edu.pe.gestion_de_estudiantes.model.Estudiante;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EstudianteDAO {

    public boolean registrar(Estudiante e) {
        String sql = "INSERT INTO estudiantes (nombre, apellido, dni, correo, edad, carrera) VALUES (?,?,?,?,?,?)";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, e.getNombre());
            ps.setString(2, e.getApellido());
            ps.setString(3, e.getDni());
            ps.setString(4, e.getCorreo());
            ps.setInt(5, e.getEdad());
            ps.setString(6, e.getCarrera());
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("[DAO] registrar: " + ex.getMessage());
            return false;
        }
    }

    public List<Estudiante> listarTodos() {
        List<Estudiante> lista = new ArrayList<>();
        String sql = "SELECT * FROM estudiantes ORDER BY id";
        try (Connection con = Conexion.getConexion();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException ex) {
            System.err.println("[DAO] listar: " + ex.getMessage());
        }
        return lista;
    }

    public Estudiante buscarPorDni(String dni) {
        String sql = "SELECT * FROM estudiantes WHERE dni = ?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, dni);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapear(rs);
        } catch (SQLException ex) {
            System.err.println("[DAO] buscarDni: " + ex.getMessage());
        }
        return null;
    }

    public Estudiante buscarPorId(int id) {
        String sql = "SELECT * FROM estudiantes WHERE id = ?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapear(rs);
        } catch (SQLException ex) {
            System.err.println("[DAO] buscarId: " + ex.getMessage());
        }
        return null;
    }

    public boolean actualizar(Estudiante e) {
        String sql = "UPDATE estudiantes SET nombre=?, apellido=?, dni=?, correo=?, edad=?, carrera=? WHERE id=?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, e.getNombre());
            ps.setString(2, e.getApellido());
            ps.setString(3, e.getDni());
            ps.setString(4, e.getCorreo());
            ps.setInt(5, e.getEdad());
            ps.setString(6, e.getCarrera());
            ps.setInt(7, e.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("[DAO] actualizar: " + ex.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM estudiantes WHERE id = ?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("[DAO] eliminar: " + ex.getMessage());
            return false;
        }
    }

    private Estudiante mapear(ResultSet rs) throws SQLException {
        return new Estudiante(
                rs.getInt("id"),
                rs.getString("nombre"),
                rs.getString("apellido"),
                rs.getString("dni"),
                rs.getString("correo"),
                rs.getInt("edad"),
                rs.getString("carrera")
        );
    }
}