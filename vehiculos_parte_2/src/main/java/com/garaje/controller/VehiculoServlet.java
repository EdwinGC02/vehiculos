package com.garaje.controller;

import com.garaje.facade.VehiculoFacade;
import com.garaje.model.Vehiculo;
import jakarta.ejb.EJB;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

/**
 * Servlet encargado de gestionar las operaciones CRUD de la entidad {@link Vehiculo}.
 * Controla las acciones de listar, eliminar, editar, agregar y actualizar vehículos.
 * 
 * <p>Este servlet se comunica con la capa de negocio a través del EJB {@link VehiculoFacade}.
 * Dependiendo del parámetro "action" recibido, ejecuta la operación correspondiente.</p>
 * 
 * @author Edwin
 * @version 1.0
 */
@WebServlet(name="VehiculoServlet", urlPatterns={"/VehiculoServlet"})
public class VehiculoServlet extends HttpServlet {

    /**
     * Inyección del EJB que maneja la lógica de negocio de los vehículos.
     */
    @EJB
    private VehiculoFacade vehiculoFacade;

    /**
     * Procesa las solicitudes HTTP GET. 
     * Controla las acciones de listar, eliminar y editar vehículos.
     *
     * @param req  la solicitud HTTP
     * @param resp la respuesta HTTP
     * @throws ServletException si ocurre un error general en el servlet
     * @throws IOException si ocurre un error de entrada/salida
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");

        try {
            if ("listar".equals(action)) {
                // Obtener lista de vehículos y enviarla al JSP
                List<Vehiculo> lista = vehiculoFacade.listar();
                req.setAttribute("vehiculos", lista);

                RequestDispatcher rd = req.getRequestDispatcher("listarVehiculos.jsp");
                rd.forward(req, resp);

            } else if ("eliminar".equals(action)) {
                // Eliminar vehículo por ID
                try {
                    int id = Integer.parseInt(req.getParameter("id"));
                    vehiculoFacade.eliminar(id);
                    resp.sendRedirect("VehiculoServlet?action=listar");
                } catch (IllegalArgumentException | SQLException e) {
                    // Manejo de errores en la eliminación
                    req.setAttribute("error", e.getMessage());
                    List<Vehiculo> lista = vehiculoFacade.listar();
                    req.setAttribute("vehiculos", lista);
                    RequestDispatcher rd = req.getRequestDispatcher("listarVehiculos.jsp");
                    rd.forward(req, resp);
                }

            } else if ("editar".equals(action)) {
                // Cargar los datos de un vehículo para edición
                try {
                    String idParam = req.getParameter("id");
                    
                    // Debug: imprimir en consola
                    System.out.println("[DEBUG] Action: editar, ID recibido: " + idParam);
                    
                    if (idParam == null || idParam.trim().isEmpty()) {
                        throw new IllegalArgumentException("ID no proporcionado");
                    }
                    
                    int id = Integer.parseInt(idParam);
                    System.out.println("[DEBUG] Buscando vehículo con ID: " + id);
                    
                    Vehiculo vehiculo = vehiculoFacade.buscarPorId(id);
                    System.out.println("[DEBUG] Vehículo encontrado: " + (vehiculo != null));
                    
                    if (vehiculo != null) {
                        // Si el vehículo existe, lo envía a la vista de edición
                        req.setAttribute("vehiculo", vehiculo);
                        RequestDispatcher rd = req.getRequestDispatcher("editarVehiculo.jsp");
                        rd.forward(req, resp);
                    } else {
                        // Si no existe, redirigir al listado con error
                        req.setAttribute("error", "Vehículo no encontrado con ID: " + id);
                        List<Vehiculo> lista = vehiculoFacade.listar();
                        req.setAttribute("vehiculos", lista);
                        RequestDispatcher rd = req.getRequestDispatcher("listarVehiculos.jsp");
                        rd.forward(req, resp);
                    }
                } catch (NumberFormatException e) {
                    // ID inválido (no numérico)
                    System.err.println("[ERROR] ID inválido: " + e.getMessage());
                    req.setAttribute("error", "ID de vehículo inválido");
                    List<Vehiculo> lista = vehiculoFacade.listar();
                    req.setAttribute("vehiculos", lista);
                    RequestDispatcher rd = req.getRequestDispatcher("listarVehiculos.jsp");
                    rd.forward(req, resp);
                } catch (Exception e) {
                    // Error general en la carga de datos
                    System.err.println("[ERROR] Error al cargar vehículo: " + e.getMessage());
                    e.printStackTrace();
                    req.setAttribute("error", "Error al cargar el vehículo: " + e.getMessage());
                    List<Vehiculo> lista = vehiculoFacade.listar();
                    req.setAttribute("vehiculos", lista);
                    RequestDispatcher rd = req.getRequestDispatcher("listarVehiculos.jsp");
                    rd.forward(req, resp);
                }

            } else {
                // Redirigir a la página principal si no hay acción válida
                resp.sendRedirect("index.jsp");
            }
        } catch (Exception e) {
            // Error crítico general en el procesamiento GET
            System.err.println("[ERROR CRÍTICO] Error en VehiculoServlet (GET): " + e.getMessage());
            e.printStackTrace();
            throw new ServletException("Error en VehiculoServlet (GET)", e);
        }
    }

    /**
     * Procesa las solicitudes HTTP POST.
     * Controla las acciones de agregar y actualizar vehículos.
     *
     * @param req  la solicitud HTTP
     * @param resp la respuesta HTTP
     * @throws ServletException si ocurre un error general en el servlet
     * @throws IOException si ocurre un error de entrada/salida
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");

        try {
            if ("agregar".equals(action)) {
                // Crear y registrar un nuevo vehículo
                Vehiculo v = new Vehiculo();
                v.setPlaca(req.getParameter("placa"));
                v.setMarca(req.getParameter("marca"));
                v.setModelo(req.getParameter("modelo"));
                v.setColor(req.getParameter("color"));
                v.setPropietario(req.getParameter("propietario"));
                v.setAnio(Integer.parseInt(req.getParameter("anio")));

                try {
                    vehiculoFacade.agregar(v);

                    // Verificar si es un Ferrari para mostrar notificación especial
                    if ("Ferrari".equalsIgnoreCase(v.getMarca())) {
                        resp.sendRedirect("VehiculoServlet?action=listar&ferrari=true");
                    } else {
                        resp.sendRedirect("VehiculoServlet?action=listar");
                    }

                } catch (Exception e) {
                    // Manejo detallado de errores al agregar un vehículo
                    String mensajeError;

                    if (e.getCause() instanceof IllegalArgumentException) {
                        mensajeError = e.getCause().getMessage();
                    } else if (e instanceof IllegalArgumentException || e instanceof SQLException) {
                        mensajeError = e.getMessage();
                    } else {
                        mensajeError = "Ocurrió un error inesperado al agregar el vehículo.";
                        e.printStackTrace(); // Log para depuración
                    }

                    req.setAttribute("error", mensajeError);
                    RequestDispatcher rd = req.getRequestDispatcher("agregarVehiculo.jsp");
                    rd.forward(req, resp);
                }
                
            } else if ("actualizar".equals(action)) {
                // Actualizar la información de un vehículo existente
                try {
                    Vehiculo v = new Vehiculo();
                    v.setId(Integer.parseInt(req.getParameter("id")));
                    v.setPlaca(req.getParameter("placa"));
                    v.setMarca(req.getParameter("marca"));
                    v.setModelo(req.getParameter("modelo"));
                    v.setColor(req.getParameter("color"));
                    v.setPropietario(req.getParameter("propietario"));
                    v.setAnio(Integer.parseInt(req.getParameter("anio")));

                    vehiculoFacade.actualizar(v);
                    
                    // Redirigir con mensaje de éxito
                    resp.sendRedirect("VehiculoServlet?action=listar");

                } catch (Exception e) {
                    // Manejo detallado de errores al actualizar un vehículo
                    String mensajeError;

                    if (e.getCause() instanceof IllegalArgumentException) {
                        mensajeError = e.getCause().getMessage();
                    } else if (e instanceof IllegalArgumentException || e instanceof SQLException) {
                        mensajeError = e.getMessage();
                    } else {
                        mensajeError = "Ocurrió un error inesperado al actualizar el vehículo.";
                        e.printStackTrace();
                    }

                    // Recargar el vehículo y mostrar el error
                    int id = Integer.parseInt(req.getParameter("id"));
                    Vehiculo vehiculo = vehiculoFacade.buscarPorId(id);
                    req.setAttribute("vehiculo", vehiculo);
                    req.setAttribute("error", mensajeError);
                    RequestDispatcher rd = req.getRequestDispatcher("editarVehiculo.jsp");
                    rd.forward(req, resp);
                }
            }
        } catch (Exception e) {
            // Error crítico general en el procesamiento POST
            System.err.println("[ERROR CRÍTICO] Error en VehiculoServlet (POST): " + e.getMessage());
            e.printStackTrace();
            throw new ServletException("Error en VehiculoServlet (POST)", e);
        }
    }
}
