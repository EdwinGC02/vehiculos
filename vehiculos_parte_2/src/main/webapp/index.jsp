<%-- 
    Document   : index
    Created on : 6/09/2025, 8:34:01 a. m.
    Author     : ca_ge
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>GarajeApp</title>
    <!-- Bootstrap 5 -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- Iconos -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css" rel="stylesheet">
    <style>
        body {
            background: linear-gradient(135deg, #1e3c72, #2a5298);
            color: #fff;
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
            padding: 0.7rem 1.5rem;
            font-size: 1.1rem;
            transition: transform 0.2s ease, background 0.3s ease;
        }
        .btn-custom:hover {
            transform: scale(1.05);
        }
        h1 {
            font-weight: 700;
            margin-bottom: 1rem;
        }
    </style>
</head>
<body>
<div class="container">
    <div class="row justify-content-center">
        <div class="col-md-8 col-lg-6">
            <div class="card text-center bg-dark text-white p-4">
                <div class="card-body">
                    <h1 class="mb-4"><i class="bi bi-car-front-fill"></i> GarajeApp</h1>
                    <p class="lead">Sistema de gestión de vehículos</p>
                    <hr class="border-light">
                    <div class="d-grid gap-3 mt-4">
                        <a href="VehiculoServlet?action=listar" class="btn btn-primary btn-custom">
                            <i class="bi bi-list-ul"></i> Listar Vehículos
                        </a>
                        <a href="agregarVehiculo.jsp" class="btn btn-success btn-custom">
                            <i class="bi bi-plus-circle"></i> Agregar Vehículo
                        </a>
                    </div>
                </div>
                <div class="card-footer text-muted small">
                    <i class="bi bi-gear-fill"></i> Proyecto académico - 2025
                </div>
            </div>
        </div>
    </div>
</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
