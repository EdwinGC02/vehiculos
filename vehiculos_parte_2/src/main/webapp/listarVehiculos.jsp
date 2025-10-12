<%-- 
    Document   : listarVehiculos
    Created on : 6/09/2025, 8:34:56 a. m.
    Author     : ca_ge
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Listado de Vehículos</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css" rel="stylesheet">
    <style>
        body {
            background: linear-gradient(135deg, #1c92d2, #f2fcfe);
            min-height: 100vh;
            font-family: 'Segoe UI', sans-serif;
        }
        .container {
            margin-top: 60px;
        }
        h1 {
            font-weight: bold;
            color: #0d6efd;
            text-shadow: 1px 1px 3px rgba(0,0,0,0.2);
        }
        .table {
            background: #fff;
            border-radius: 12px;
            overflow: hidden;
            box-shadow: 0px 4px 15px rgba(0,0,0,0.1);
        }
        .btn-danger, .btn-warning {
            border-radius: 20px;
            padding: 6px 14px;
        }
        .btn-primary {
            border-radius: 20px;
            padding: 10px 20px;
        }
        .back-link {
            margin-top: 20px;
        }
        .action-buttons {
            display: flex;
            gap: 8px;
            justify-content: center;
        }
        
        /* Estilos para el modal de Ferrari */
        .ferrari-modal .modal-content {
            background: linear-gradient(135deg, #1c92d2, #f2fcfe);
            border: 4px solid #0d6efd;
            border-radius: 1.5rem;
            box-shadow: 0 0 40px rgba(13, 110, 253, 0.6);
        }
        
        .ferrari-modal .modal-header {
            border-bottom: 3px solid #0d6efd;
            background: rgba(13, 110, 253, 0.15);
            border-radius: 1.5rem 1.5rem 0 0;
        }
        
        .ferrari-modal .modal-title {
            color: #0d6efd;
            font-weight: bold;
            font-size: 1.5rem;
            text-shadow: 2px 2px 4px rgba(0,0,0,0.2);
        }
        
        .ferrari-modal .modal-body {
            padding: 2.5rem;
        }
        
        .ferrari-icon {
            font-size: 5rem;
            color: #0d6efd;
            animation: pulse 1.5s infinite;
            text-shadow: 0 0 20px rgba(13, 110, 253, 0.5);
        }
        
        .ferrari-text {
            font-size: 1.3rem;
            color: #0d6efd;
            font-weight: 700;
            text-align: center;
            margin: 0;
        }
        
        .ferrari-subtext {
            font-size: 1.1rem;
            color: #1c92d2;
            font-weight: 600;
            text-align: center;
            margin-top: 1rem;
        }
        
        @keyframes pulse {
            0%, 100% { 
                transform: scale(1); 
                filter: drop-shadow(0 0 5px rgba(13, 110, 253, 0.5));
            }
            50% { 
                transform: scale(1.15); 
                filter: drop-shadow(0 0 15px rgba(13, 110, 253, 0.8));
            }
        }
        
        .sparkle {
            position: absolute;
            font-size: 2rem;
            color: #ffd700;
            animation: sparkle 2s infinite;
        }
        
        @keyframes sparkle {
            0%, 100% { opacity: 0; transform: scale(0); }
            50% { opacity: 1; transform: scale(1); }
        }
        
        .sparkle-1 { top: 10%; left: 10%; animation-delay: 0s; }
        .sparkle-2 { top: 15%; right: 15%; animation-delay: 0.3s; }
        .sparkle-3 { bottom: 20%; left: 20%; animation-delay: 0.6s; }
        .sparkle-4 { bottom: 15%; right: 10%; animation-delay: 0.9s; }
    </style>
</head>
<body>
<div class="container text-center">
    <h1 class="mb-4">Vehículos Registrados</h1>
    <c:if test="${not empty error}">
        <div class="alert alert-danger" role="alert">
            ${error}
        </div>
    </c:if>
    <c:if test="${not empty mensaje}">
        <div class="alert alert-success" role="alert">
            ${mensaje}
        </div>
    </c:if>
    <div class="table-responsive">
        <table class="table table-striped table-hover align-middle">
            <thead class="table-primary">
                <tr>
                    <th>ID</th>
                    <th>Placa</th>
                    <th>Marca</th>
                    <th>Modelo</th>
                    <th>Color</th>
                    <th>Propietario</th>
                    <th>Año</th>
                    <th>Acciones</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="v" items="${vehiculos}">
                    <tr>
                        <td>${v.id}</td>
                        <td>${v.placa}</td>
                        <td>${v.marca}</td>
                        <td>${v.modelo}</td>
                        <td>
                            <span class="badge bg-secondary">${v.color}</span>
                        </td>
                        <td>${v.propietario}</td>
                        <td>${v.anio}</td>
                        <td>
                            <div class="action-buttons">
                                <a href="VehiculoServlet?action=editar&id=${v.id}" 
                                   class="btn btn-warning btn-sm">
                                    Editar
                                </a>
                                <a href="VehiculoServlet?action=eliminar&id=${v.id}" 
                                   class="btn btn-danger btn-sm"
                                   onclick="return confirm('¿Seguro que deseas eliminar este vehículo?');">
                                    Eliminar
                                </a>
                            </div>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
    <div class="back-link">
        <a href="index.jsp" class="btn btn-primary">Volver al Inicio</a>
    </div>
</div>

<!-- Modal de notificación Ferrari -->
<div class="modal fade ferrari-modal" id="ferrariModal" tabindex="-1" aria-hidden="true" data-bs-backdrop="static" data-bs-keyboard="false">
    <div class="modal-dialog modal-dialog-centered">
        <div class="modal-content">
            <div class="modal-header">
                <h5 class="modal-title w-100 text-center">
                    <i class="bi bi-star-fill"></i> ¡VEHÍCULO PREMIUM AGREGADO! <i class="bi bi-star-fill"></i>
                </h5>
            </div>
            <div class="modal-body position-relative">
                <span class="sparkle sparkle-1">✨</span>
                <span class="sparkle sparkle-2">✨</span>
                <span class="sparkle sparkle-3">✨</span>
                <span class="sparkle sparkle-4">✨</span>
                
                <div class="ferrari-icon mb-3">
                    <i class="bi bi-trophy-fill"></i>
                </div>
                <p class="ferrari-text">
                    🏎️ ¡Se ha registrado un FERRARI en el sistema! 🏎️
                </p>
                <p class="ferrari-subtext">
                    <i class="bi bi-speedometer2"></i> Vehículo de ultra lujo detectado
                </p>
            </div>
        </div>
    </div>
</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

<script>
    // Verificar si se debe mostrar el modal de Ferrari
    window.addEventListener('DOMContentLoaded', function() {
        // Obtener parámetro de la URL
        const urlParams = new URLSearchParams(window.location.search);
        const mostrarFerrari = urlParams.get('ferrari');
        
        if (mostrarFerrari === 'true') {
            // Mostrar el modal
            const ferrariModal = new bootstrap.Modal(document.getElementById('ferrariModal'));
            ferrariModal.show();
            
            // Cerrar automáticamente después de 3 segundos
            setTimeout(function() {
                ferrariModal.hide();
                
                // Limpiar la URL después de cerrar el modal
                setTimeout(function() {
                    const newUrl = window.location.pathname + '?action=listar';
                    window.history.replaceState({}, '', newUrl);
                }, 500);
            }, 10000);
        }
    });
</script>

</body>
</html>