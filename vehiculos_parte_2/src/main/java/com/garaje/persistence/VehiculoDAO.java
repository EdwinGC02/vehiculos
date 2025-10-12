package com.garaje.persistence;

import com.garaje.model.Vehiculo;
import java.sql.*;
import java.util.*;

/**
 * Clase {@code VehiculoDAO} que proporciona las operaciones CRUD
 * (Crear, Leer, Actualizar y Eliminar) sobre la tabla {@code vehiculos}
 * en la base de datos.
 *
 * <p>Esta clase actúa como un puente entre la capa de persistencia
 * y la lógica de negocio, encapsulando todas las operaciones JDBC
 * relacionadas con la entidad {@link Vehiculo}.</p>
 *
 * <p>Se recomienda manejar las excepciones SQL en capas superiores
 * para mantener la separación de responsabilidades.</p>
 *
 * @author
 * Edwin Gelvez y Joan Bernal
 * @version 1.0
 * @since 05/09/2025
 */
public class VehiculoDAO {

    /** Conexión activa a la base de datos. */
    private final Connection con;

    /**
     * Crea una nueva instancia de {@code VehiculoDAO} con una conexión JDBC activa.
     *
     * @param con conexión abierta y válida hacia la base de datos
     */
    public VehiculoDAO(Connection con) {
        this.con = con;
    }

    /**
     * Obtiene todos los vehículos registrados en la base de datos.
     *
     * @return lista de objetos {@link Vehiculo} o lista vacía si no hay registros
     * @throws SQLException si ocurre un error durante la consulta SQL
     */
    public List<Vehiculo> listar() throws SQLException {
        List<Vehiculo> lista = new ArrayList<>();
        String sql = "SELECT * FROM vehiculos";
        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Vehiculo v = new Vehiculo(
                        rs.getInt("id"),
                        rs.getString("placa"),
                        rs.getString("marca"),
                        rs.getString("modelo"),
                        rs.getString("color"),
                        rs.getString("propietario"),
                        rs.getInt("anio")
                );
                lista.add(v);
            }
        } catch (SQLException ex) {
            System.err.println("Error al listar vehículos: " + ex.getMessage());
            throw ex;
        }
        return lista;
    }

    /**
     * Busca un vehículo en la base de datos por su identificador único.
     *
     * @param id identificador del vehículo a buscar
     * @return el objeto {@link Vehiculo} correspondiente, o {@code null} si no se encuentra
     * @throws SQLException si ocurre un error durante la ejecución del SQL
     */
    public Vehiculo buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM vehiculos WHERE id=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Vehiculo(
                        rs.getInt("id"),
                        rs.getString("placa"),
                        rs.getString("marca"),
                        rs.getString("modelo"),
                        rs.getString("color"),
                        rs.getString("propietario"),
                        rs.getInt("anio")
                );
            }
        } catch (SQLException ex) {
            System.err.println("Error al buscar vehículo por id: " + ex.getMessage());
            throw ex;
        }
        return null;
    }

    /**
     * Busca un vehículo en la base de datos por su número de placa.
     * Este método es útil para evitar duplicidades antes de registrar un nuevo vehículo.
     *
     * @param placa número de placa a buscar
     * @return el vehículo correspondiente o {@code null} si no existe
     * @throws SQLException si ocurre un error durante la consulta
     */
    public Vehiculo buscarPorPlaca(String placa) throws SQLException {
        String sql = "SELECT * FROM vehiculos WHERE placa=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, placa);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Vehiculo(
                        rs.getInt("id"),
                        rs.getString("placa"),
                        rs.getString("marca"),
                        rs.getString("modelo"),
                        rs.getString("color"),
                        rs.getString("propietario"),
                        rs.getInt("anio")
                );
            }
        } catch (SQLException ex) {
            System.err.println("Error al buscar vehículo por placa: " + ex.getMessage());
            throw ex;
        }
        return null;
    }

    /**
     * Verifica si ya existe un vehículo registrado con una placa específica.
     *
     * @param placa número de placa a verificar
     * @return {@code true} si la placa ya existe, {@code false} en caso contrario
     * @throws SQLException si ocurre un error durante la verificación
     */
    public boolean existePlaca(String placa) throws SQLException {
        String sql = "SELECT COUNT(*) FROM vehiculos WHERE placa=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, placa);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException ex) {
            System.err.println("Error al verificar placa: " + ex.getMessage());
            throw ex;
        }
        return false;
    }

    /**
     * Inserta un nuevo vehículo en la base de datos.
     *
     * @param v objeto {@link Vehiculo} con los datos a registrar
     * @throws SQLException si ocurre un error al ejecutar la sentencia SQL
     */
    public void agregar(Vehiculo v) throws SQLException {
        String sql = "INSERT INTO vehiculos (placa, marca, modelo, color, propietario, anio) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, v.getPlaca());
            ps.setString(2, v.getMarca());
            ps.setString(3, v.getModelo());
            ps.setString(4, v.getColor());
            ps.setString(5, v.getPropietario());
            ps.setInt(6, v.getAnio());
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.err.println("Error al agregar vehículo: " + ex.getMessage());
            throw ex;
        }
    }

    /**
     * Actualiza los datos de un vehículo existente según su identificador.
     *
     * @param v objeto {@link Vehiculo} con los nuevos datos
     * @throws SQLException si ocurre un error durante la actualización
     */
    public void actualizar(Vehiculo v) throws SQLException {
        String sql = "UPDATE vehiculos SET placa=?, marca=?, modelo=?, color=?, propietario=?, anio=? WHERE id=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, v.getPlaca());
            ps.setString(2, v.getMarca());
            ps.setString(3, v.getModelo());
            ps.setString(4, v.getColor());
            ps.setString(5, v.getPropietario());
            ps.setInt(6, v.getAnio());
            ps.setInt(7, v.getId());
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.err.println("Error al actualizar vehículo: " + ex.getMessage());
            throw ex;
        }
    }

    /**
     * Elimina un vehículo de la base de datos según su identificador.
     *
     * @param id identificador único del vehículo a eliminar
     * @throws SQLException si ocurre un error durante la eliminación
     */
    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM vehiculos WHERE id=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.err.println("Error al eliminar vehículo: " + ex.getMessage());
            throw ex;
        }
    }
}
