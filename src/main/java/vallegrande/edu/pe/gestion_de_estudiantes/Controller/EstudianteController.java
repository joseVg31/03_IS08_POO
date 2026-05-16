package vallegrande.edu.pe.gestion_de_estudiantes.Controller;
// Validaciones completas para el módulo de estudiantes

import vallegrande.edu.pe.gestion_de_estudiantes.Dao.EstudianteDAO;
import vallegrande.edu.pe.gestion_de_estudiantes.model.Estudiante;
import java.util.List;

public class EstudianteController {

    private EstudianteDAO dao = new EstudianteDAO();

    public String registrarEstudiante(String nombre, String apellido, String dni,
                                      String correo, String edadStr, String carrera) {
        String error = validar(nombre, apellido, dni, correo, edadStr, carrera);
        if (error != null) return error;
        if (dao.buscarPorDni(dni) != null) return "Ya existe un estudiante con ese DNI.";
        Estudiante e = new Estudiante(0, nombre, apellido, dni, correo, Integer.parseInt(edadStr), carrera);
        dao.registrar(e);
        return null;
    }

    public List<Estudiante> listarEstudiantes() {
        return dao.listarTodos();
    }

    public Estudiante buscarPorId(int id) {
        return dao.buscarPorId(id);
    }

    public String actualizarEstudiante(int id, String nombre, String apellido, String dni,
                                       String correo, String edadStr, String carrera) {
        String error = validar(nombre, apellido, dni, correo, edadStr, carrera);
        if (error != null) return error;
        Estudiante existe = dao.buscarPorDni(dni);
        if (existe != null && existe.getId() != id) return "Ese DNI ya pertenece a otro estudiante.";
        dao.actualizar(new Estudiante(id, nombre, apellido, dni, correo, Integer.parseInt(edadStr), carrera));
        return null;
    }

    public boolean eliminarEstudiante(int id) {
        return dao.eliminar(id);
    }

    private String validar(String nombre, String apellido, String dni,
                           String correo, String edadStr, String carrera) {
        if (nombre.isEmpty() || apellido.isEmpty() || dni.isEmpty() ||
                correo.isEmpty() || edadStr.isEmpty() || carrera.isEmpty())
            return "Todos los campos son obligatorios.";
        if (!nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+"))
            return "El nombre no debe contener números.";
        if (!apellido.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+"))
            return "El apellido no debe contener números.";
        if (!dni.matches("\\d{8}"))
            return "El DNI debe tener exactamente 8 dígitos.";
        if (!correo.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"))
            return "El correo no es válido.";
        try {
            int edad = Integer.parseInt(edadStr);
            if (edad <= 0) return "La edad debe ser mayor a 0.";
        } catch (NumberFormatException e) {
            return "La edad debe ser un número.";
        }
        return null;
    }
}