---------------------------------------------------------
README - Proyecto Vehículos Parte 2
Autores: Edwin Gelvez y Joan Bernal
Fecha de creación: 05/09/2025
Versión: 1.0
---------------------------------------------------------
1. DESCRIPCIÓN GENERAL
---------------------------------------------------------
El proyecto “Vehículos Parte 2” es una aplicación Java EE
desarrollada con Apache NetBeans 23, que implementa un
sistema de registro y administración de vehículos.

La aplicación sigue una arquitectura por capas con el
patrón MVC (Modelo – Vista – Controlador) y la separación
de responsabilidades a través de los paquetes:
 - com.garaje.model       → Entidades (modelo de datos)
 - com.garaje.persistence → Persistencia y acceso a BD
 - com.garaje.facade      → Lógica de negocio / Fachada
 - com.garaje.controller  → Controladores web (Servlets)

El sistema se conecta a una base de datos MySQL mediante
JDBC o un DataSource configurado en el servidor Jakarta EE.

---------------------------------------------------------
2. ARQUITECTURA DEL SISTEMA
---------------------------------------------------------
El sistema está dividido en cuatro capas principales:

[ Presentación (Servlet / JSP) ]
        ↓
[ Lógica de Negocio (Fachada) ]
        ↓
[ Persistencia (DAO / JDBC) ]
        ↓
[ Modelo (Entidad JPA) ]

Cada capa tiene una función específica:
 - Modelo: Define la estructura de los datos (Vehiculo.java)
 - Persistencia: Gestiona las operaciones CRUD en MySQL
 - Fachada: Aplica las reglas de negocio y validaciones
 - Controlador: Interactúa con el usuario mediante HTTP

La comunicación se realiza de forma descendente:
Servlet → Facade → DAO → Base de Datos.

---------------------------------------------------------
3. CONVENCIONES DE NOMBRES
---------------------------------------------------------
Se utilizan las siguientes convenciones en todo el proyecto:

- Clases: Estilo PascalCase
    Ejemplo: VehiculoFacade, VehiculoDAO, Conexion
- Métodos y variables: Estilo camelCase
    Ejemplo: listarVehiculos(), buscarPorId(), propietario
- Constantes: Estilo UPPER_CASE
    Ejemplo: URL, USER, PASS
- Paquetes: Nombres en minúsculas
    Ejemplo: com.garaje.facade
- JSP: Nombres descriptivos en minúsculas
    Ejemplo: listarVehiculos.jsp, editarVehiculo.jsp
- Archivos JavaDoc: Documentar cada clase y método
    con una breve descripción de su funcionalidad.

---------------------------------------------------------
4. USO DE GIT
---------------------------------------------------------
El proyecto debe gestionarse con un repositorio Git (GitHub,
GitLab o BitBucket) siguiendo buenas prácticas de trabajo
colaborativo.

Reglas y convenciones:
 - Cada integrante trabaja en su propia rama:
     • feature/<nombre_funcionalidad>
     • bugfix/<correccion>
 - Los commits deben ser descriptivos:
     Ejemplo: "Implementa validación de año en VehiculoFacade"
 - Antes de realizar un merge a la rama principal, otro miembro
   del equipo debe revisar el código (Pull Request / Merge Request).
 - Cada clase y método debe estar correctamente documentado
   con comentarios JavaDoc.
 - Archivo README.md (este documento) incluido en el repositorio.

---------------------------------------------------------
5. CÓMO EJECUTAR EL SISTEMA
---------------------------------------------------------
REQUISITOS:
 - Apache NetBeans IDE 23
 - JDK 23
 - MySQL Server 8.0 o superior
 - Servidor Jakarta EE (GlassFish, Payara o TomEE)
 - Driver JDBC MySQL Connector/J

PASOS DE CONFIGURACIÓN:
 1. Crear la base de datos en MySQL:
    -------------------------------------------------
    CREATE DATABASE garage;
    USE garage;
    CREATE TABLE vehiculos (
      id INT AUTO_INCREMENT PRIMARY KEY,
      placa VARCHAR(20) NOT NULL,
      marca VARCHAR(30) NOT NULL,
      modelo VARCHAR(30) NOT NULL,
      color VARCHAR(20),
      propietario VARCHAR(50) NOT NULL,
      anio INT NOT NULL
    );
    -------------------------------------------------

 2. Configurar el archivo Conexion.java (si usas JDBC directo):
    URL:  jdbc:mysql://localhost:3306/garage
    USER: root (configurarla para las bases de datos NO OLVIDAR)
    PASS: root123 (configurarla para las bases de datos NO OLVIDAR)

 3. Si usas un servidor Jakarta EE, definir un DataSource JNDI:
    Nombre JNDI: jdbc/garageDB

 4. Abrir el proyecto en Apache NetBeans 23.

 5. Compilar y ejecutar el proyecto:
    - Desde NetBeans, clic derecho en el proyecto → “Run”
    - O ejecutar en navegador:
        http://localhost:8080/vehiculos_parte_2/

 6. Validar las operaciones CRUD:
    - Listar vehículos
    - Agregar nuevo vehículo
    - Editar vehículo existente
    - Eliminar vehículo

---------------------------------------------------------


6. REGLAS DE NEGOCIO IMPLEMENTADAS
---------------------------------------------------------
1. No permitir agregar vehículos con placa duplicada.
2. Propietario con mínimo 5 caracteres.
3. Marca, modelo y placa con al menos 3 caracteres.
4. Colores permitidos: Rojo, Azul, Amarillo, Rosado, Morado,
   Negro, Blanco, Gris, Verde.
5. Vehículos con más de 20 años de antigüedad no son aceptados.
6. Validación contra SQL Injection (simulada).
7. Si la marca es “Ferrari”, se muestra notificación simulada.
8. No se puede eliminar vehículos del propietario “Administrador”.

---------------------------------------------------------


7. AUTORES
---------------------------------------------------------
Proyecto desarrollado por:
 - Edwin Gelvez
 - Joan Bernal

Curso: Desarrollo Empresarial en Java EE  
Docente: Ing. Genner Andrés Carrillo  
Institución: [Agregar nombre de la institución]

---------------------------------------------------------
FIN DEL DOCUMENTO
=========================================================