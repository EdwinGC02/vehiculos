package com.garaje.facade;

import com.garaje.model.Vehiculo;
import com.garaje.persistence.VehiculoDAO;
import jakarta.annotation.Resource;
import jakarta.ejb.Stateless;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.Year;
import java.util.Arrays;
import java.util.List;

/**
 * {@code VehiculoFacade} actúa como una capa intermedia (fachada)
 * entre la lógica de negocio y el acceso a datos (DAO).
 * <p>
 * Aquí se definen las reglas de negocio y validaciones que deben
 * cumplirse antes de ejecutar operaciones CRUD sobre la entidad {@link Vehiculo}.
 * </p>
 *
 * <p>Esta clase utiliza un {@link DataSource} configurado en el servidor de aplicaciones
 * para obtener las conexiones a la base de datos.</p>
 *
 * @author Edwin
 * @version 1.0
 */
@Stateless
public class VehiculoFacade {

    /**
     * Fuente de datos inyectada desde el contenedor de aplicaciones (JNDI).
     * Define la conexión con la base de datos configurada en el servidor.
     */
    @Resource(lookup = "jdbc/garageDB")
    private DataSource ds;

    /**
     * Obtiene la lista completa de vehículos registrados en la base de datos.
     *
     * @return una lista con todos los vehículos disponibles
     * @throws SQLException si ocurre un error al acceder a la base de datos
     */
    public List<Vehiculo> listar() throws SQLException {
        try (Connection con = ds.getConnection()) {
            VehiculoDAO dao = new VehiculoDAO(con);
            return dao.listar();
        }
    }

    /**
     * Busca un vehículo por su identificador único.
     *
     * @param id identificador del vehículo
     * @return el vehículo correspondiente, o {@code null} si no existe
     * @throws SQLException si ocurre un error de conexión o consulta
     */
    public Vehiculo buscarPorId(int id) throws SQLException {
        try (Connection con = ds.getConnection()) {
            VehiculoDAO dao = new VehiculoDAO(con);
            return dao.buscarPorId(id);
        }
    }

    /**
     * Agrega un nuevo vehículo en el sistema tras aplicar validaciones de negocio.
     * <p>Reglas implementadas:</p>
     * <ul>
     *   <li>No permitir placa duplicada.</li>
     *   <li>El propietario no puede ser vacío ni tener menos de 5 caracteres.</li>
     *   <li>Marca, modelo y placa deben tener al menos 3 caracteres.</li>
     *   <li>El color debe pertenecer a una lista predefinida.</li>
     *   <li>No se aceptan vehículos con más de 20 años de antigüedad.</li>
     *   <li>Validación simple contra posibles intentos de SQL Injection.</li>
     *   <li>Si la marca es “Ferrari”, se muestra una notificación simulada.</li>
     * </ul>
     *
     * @param v el vehículo a registrar
     * @throws SQLException si ocurre un error al interactuar con la base de datos
     * @throws IllegalArgumentException si alguna regla de negocio es violada
     */
    public void agregar(Vehiculo v) throws SQLException {
        validarCampos(v);

        try (Connection con = ds.getConnection()) {
            VehiculoDAO dao = new VehiculoDAO(con);

            // Validar placa duplicada
            Vehiculo existente = dao.buscarPorPlaca(v.getPlaca());
            if (existente != null) {
                throw new IllegalArgumentException("La placa ya existe en el sistema.");
            }

            dao.agregar(v);

            // Notificación simulada si es Ferrari
            if ("Ferrari".equalsIgnoreCase(v.getMarca())) {
                System.out.println("[NOTIFICACIÓN] Se agregó un Ferrari al sistema.");
            }
        }
    }

    /**
     * Actualiza los datos de un vehículo existente aplicando validaciones de negocio.
     * <p>Reglas implementadas:</p>
     * <ul>
     *   <li>Validar que el vehículo exista antes de modificarlo.</li>
     *   <li>Aplicar las mismas validaciones de campos que en la inserción.</li>
     *   <li>Si la placa fue modificada, validar que no esté repetida en otro vehículo.</li>
     * </ul>
     *
     * @param v el vehículo con los datos actualizados
     * @throws SQLException si ocurre un error de conexión o actualización
     * @throws IllegalArgumentException si las reglas de negocio no se cumplen
     */
    public void actualizar(Vehiculo v) throws SQLException {
        validarCampos(v);

        try (Connection con = ds.getConnection()) {
            VehiculoDAO dao = new VehiculoDAO(con);

            // Verificar existencia
            Vehiculo existente = dao.buscarPorId(v.getId());
            if (existente == null) {
                throw new IllegalArgumentException("No se puede actualizar: el vehículo no existe.");
            }

            // Validar placa duplicada si fue modificada
            if (!existente.getPlaca().equals(v.getPlaca())) {
                Vehiculo vehiculoConMismaPlaca = dao.buscarPorPlaca(v.getPlaca());
                if (vehiculoConMismaPlaca != null) {
                    throw new IllegalArgumentException("La placa ya existe en otro vehículo del sistema.");
                }
            }

            dao.actualizar(v);
        }
    }

    /**
     * Elimina un vehículo según su ID, aplicando reglas de negocio.
     * <p>Reglas implementadas:</p>
     * <ul>
     *   <li>No se puede eliminar si el propietario es "Administrador".</li>
     *   <li>Se verifica que el vehículo exista antes de eliminarlo.</li>
     * </ul>
     *
     * @param id identificador del vehículo a eliminar
     * @throws SQLException si ocurre un error al eliminar o consultar la base de datos
     * @throws IllegalArgumentException si el vehículo no existe o no puede eliminarse
     */
    public void eliminar(int id) throws SQLException {
        try (Connection con = ds.getConnection()) {
            VehiculoDAO dao = new VehiculoDAO(con);

            Vehiculo v = dao.buscarPorId(id);
            if (v == null) {
                throw new IllegalArgumentException("No se puede eliminar: vehículo no existe.");
            }

            if ("Administrador".equalsIgnoreCase(v.getPropietario())) {
                throw new IllegalArgumentException("No se puede eliminar un vehículo del propietario Administrador.");
            }

            dao.eliminar(id);
        }
    }

    /**
     * Aplica un conjunto de validaciones comunes a las operaciones de agregar y actualizar vehículos.
     * <p>Verifica la longitud de los campos, el color, el año del vehículo y la posible
     * presencia de patrones sospechosos que indiquen SQL Injection.</p>
     *
     * @param v el vehículo a validar
     * @throws IllegalArgumentException si alguno de los campos viola las reglas definidas
     */
    private void validarCampos(Vehiculo v) {
        // Propietario no vacío ni menor a 5 caracteres
        if (v.getPropietario() == null || v.getPropietario().trim().length() < 5) {
            throw new IllegalArgumentException("El propietario no puede estar vacío ni tener menos de 5 caracteres.");
        }

        // Marca, modelo y placa con al menos 3 caracteres
        if (v.getMarca() == null || v.getMarca().trim().length() < 3) {
            throw new IllegalArgumentException("La marca debe tener al menos 3 caracteres.");
        }
        if (v.getModelo() == null || v.getModelo().trim().length() < 3) {
            throw new IllegalArgumentException("El modelo debe tener al menos 3 caracteres.");
        }
        if (v.getPlaca() == null || v.getPlaca().trim().length() < 3) {
            throw new IllegalArgumentException("La placa debe tener al menos 3 caracteres.");
        }

        // Validar color de lista predefinida
        List<String> coloresValidos = Arrays.asList("Rojo", "Azul", "Amarillo", "Rosado", "Morado", "Negro", "Blanco", "Gris", "Verde");
        if (v.getColor() == null || !coloresValidos.contains(v.getColor())) {
            throw new IllegalArgumentException("El color debe ser uno de los siguientes: " + coloresValidos);
        }

        // No permitir más de 20 años de antigüedad
        int anioActual = Year.now().getValue();
        if (v.getAnio() < (anioActual - 20)) {
            throw new IllegalArgumentException("No se aceptan vehículos con más de 20 años de antigüedad.");
        }

        // Validar contra SQL Injection (simulado)
        if (contieneSQLInjection(v.getMarca()) ||
            contieneSQLInjection(v.getModelo()) ||
            contieneSQLInjection(v.getPlaca()) ||
            contieneSQLInjection(v.getPropietario())) {
            throw new IllegalArgumentException("Datos inválidos detectados (posible SQL Injection).");
        }
    }

    /**
     * Simula la detección de posibles intentos de SQL Injection
     * buscando patrones de palabras clave SQL en minúsculas.
     *
     * @param campo el texto a validar
     * @return {@code true} si el texto contiene palabras o caracteres sospechosos,
     *         {@code false} en caso contrario
     */
    private boolean contieneSQLInjection(String campo) {
        if (campo == null) return false;
        String lower = campo.toLowerCase();
        return lower.contains("drop ") || lower.contains("delete ") ||
               lower.contains("insert ") || lower.contains("update ") ||
               lower.contains("--") || lower.contains(";");
    }
}
