<%-- 
    Document   : agregarVehiculo
    Created on : 6/09/2025, 8:35:20 a. m.
    Author     : ca_ge
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Agregar Vehículo</title>
    <!-- Bootstrap 5 -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- Iconos -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css" rel="stylesheet">
    <style>
        body {
            background: linear-gradient(135deg, #1e3c72, #2a5298);
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }
        .card {
            border-radius: 1.5rem;
            box-shadow: 0 8px 20px rgba(0,0,0,0.3);
        }
        .btn-custom {
            border-radius: 2rem;
            padding: 0.6rem 1.2rem;
            font-size: 1rem;
            transition: transform 0.2s ease, background 0.3s ease;
        }
        .btn-custom:hover {
            transform: scale(1.05);
        }
        h1 {
            font-weight: 700;
        }
        label {
            font-weight: 500;
        }
    </style>
</head>
<body>
<div class="container">
    <div class="row justify-content-center">
        <div class="col-md-8 col-lg-6">
            <div class="card bg-dark text-white p-4">
                <div class="card-body">
                    <h1 class="text-center mb-4"><i class="bi bi-plus-circle"></i> Nuevo Vehículo</h1>
                    <c:if test="${not empty error}">
                        <div style="color:red; font-weight:bold;">
                            ${error}
                        </div>
                    </c:if>
                    <form action="VehiculoServlet" method="post" class="needs-validation" novalidate>
                        <input type="hidden" name="action" value="agregar"/>

                        <div class="mb-3">
                            <label class="form-label"><i class="bi bi-upc-scan"></i> Placa</label>
                            <input type="text" name="placa" class="form-control" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label"><i class="bi bi-asterisk"></i> Marca</label>
                            <input type="text" name="marca" class="form-control" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label"><i class="bi bi-diagram-3"></i> Modelo</label>
                            <input type="text" name="modelo" class="form-control" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label"><i class="bi bi-palette"></i> Color</label>
                            <select name="color" class="form-select" required>
                                <option value="" disabled selected hidden>Seleccionar</option>
                                <option value="Rojo">Rojo</option>
                                <option value="Azul">Azul</option>
                                <option value="Amarillo">Amarillo</option>
                                <option value="Rosado">Rosado</option>
                                <option value="Morado">Morado</option>
                                <option value="Negro">Negro</option>
                                <option value="Blanco">Blanco</option>
                                <option value="Gris">Gris</option>
                                <option value="Verde">Verde</option>
                            </select>
                        </div>

                        <div class="mb-3">
                            <label class="form-label"><i class="bi bi-person"></i> Propietario</label>
                            <input type="text" name="propietario" class="form-control" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label"><i class="bi bi-calendar-event"></i> Año</label>
                            <input type="number" name="anio" class="form-control" required>
                        </div>

                        <div class="d-grid gap-3 mt-4">
                            <button type="submit" class="btn btn-success btn-custom">
                                <i class="bi bi-check-circle"></i> Guardar
                            </button>
                            <a href="index.jsp" class="btn btn-outline-light btn-custom">
                                <i class="bi bi-arrow-left"></i> Volver
                            </a>
                        </div>
                    </form>
                </div>
                <div style="color: white" class="card-footer text-center text-muted small">
                    <i class="bi bi-gear-fill"></i> GarajeApp - 2025
                </div>
            </div>
        </div>
    </div>
</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
