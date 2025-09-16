import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EstudianteDAO {
    private Connection conn;

    public EstudianteDAO() {
    conn = ConexionBD.getConnection();
    System.out.println("Conexión establecida: " + conn);
}


    // INSERTAR
    public void insertarEstudiante(Estudiante est) {
        String sql = "INSERT INTO estudiantes(nombre, apellido, correo, edad, estado_civil) VALUES (?,?,?,?,?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, est.getNombre());
            stmt.setString(2, est.getApellido());
            stmt.setString(3, est.getCorreo());
            stmt.setInt(4, est.getEdad());
            stmt.setString(5, est.getEstadoCivil());
            stmt.executeUpdate();
            System.out.println("✅ Estudiante insertado");
        } catch (SQLException e) {
            System.out.println("❌ Error insertando: " + e.getMessage());
        }
    }

    // ACTUALIZAR (sin correo ni ID)
    public void actualizarEstudiante(Estudiante est) {
        String sql = "UPDATE estudiantes SET nombre=?, apellido=?, edad=?, estado_civil=? WHERE correo=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, est.getNombre());
            stmt.setString(2, est.getApellido());
            stmt.setInt(3, est.getEdad());
            stmt.setString(4, est.getEstadoCivil());
            stmt.setString(5, est.getCorreo());
            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Estudiante actualizado");
            } else {
                System.out.println("⚠️ No se encontró estudiante con ese correo");
            }
        } catch (SQLException e) {
            System.out.println("❌ Error actualizando: " + e.getMessage());
        }
    }

    // ELIMINAR
    public void eliminarEstudiante(String correo) {
        String sql = "DELETE FROM estudiantes WHERE correo=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, correo);
            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Estudiante eliminado");
            } else {
                System.out.println("⚠️ No se encontró estudiante con ese correo");
            }
        } catch (SQLException e) {
            System.out.println("❌ Error eliminando: " + e.getMessage());
        }
    }

    // CONSULTAR TODOS
    public List<Estudiante> listarEstudiantes() {
        List<Estudiante> lista = new ArrayList<>();
        String sql = "SELECT * FROM estudiantes";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Estudiante e = new Estudiante();
                e.setId(rs.getInt("id"));
                e.setNombre(rs.getString("nombre"));
                e.setApellido(rs.getString("apellido"));
                e.setCorreo(rs.getString("correo"));
                e.setEdad(rs.getInt("edad"));
                e.setEstadoCivil(rs.getString("estado_civil"));
                lista.add(e);
            }
        } catch (SQLException e) {
            System.out.println("❌ Error consultando: " + e.getMessage());
        }
        return lista;
    }

    // CONSULTAR POR EMAIL
    public Estudiante buscarPorCorreo(String correo) {
        Estudiante e = null;
        String sql = "SELECT * FROM estudiantes WHERE correo=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, correo);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                e = new Estudiante();
                e.setId(rs.getInt("id"));
                e.setNombre(rs.getString("nombre"));
                e.setApellido(rs.getString("apellido"));
                e.setCorreo(rs.getString("correo"));
                e.setEdad(rs.getInt("edad"));
                e.setEstadoCivil(rs.getString("estado_civil"));
            }
        } catch (SQLException ex) {
            System.out.println("❌ Error buscando: " + ex.getMessage());
        }
        return e;
    }
}
