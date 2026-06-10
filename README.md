# MiniMarket Plus - Seguridad Backend S3

## Descripcion del proyecto

Proyecto backend desarrollado con Spring Boot para la actividad sumativa de la Semana 3 de Desarrollo Backend II.

El sistema corresponde a MiniMarket Plus y fue reforzado con mecanismos de seguridad usando Spring Security, JWT, roles, permisos y validaciones basicas contra amenazas comunes.

## Tecnologias utilizadas

- Java 17
- Spring Boot 3.4.1
- Spring Web
- Spring Data JPA
- Spring Security
- JWT con JJWT
- H2 Database
- Maven

## Seguridad implementada

### Autenticacion con JWT

Se implemento el endpoint publico:

POST /auth/login

Este endpoint valida usuario y clave. Si las credenciales son correctas, genera un token JWT firmado.

### Autorizacion basada en roles

Se definieron tres roles:

- ROLE_ADMIN
- ROLE_EMPLEADO
- ROLE_CLIENTE

Usuarios de prueba:

- admin / admin123 / ROLE_ADMIN
- empleado / empleado123 / ROLE_EMPLEADO
- cliente / cliente123 / ROLE_CLIENTE

## Reglas principales de acceso

- /auth/login: publico
- /public/**: publico
- /api/usuarios/**: solo ADMIN
- GET /api/productos/**: ADMIN, EMPLEADO, CLIENTE
- POST /api/productos/**: ADMIN, EMPLEADO
- PUT /api/productos/**: ADMIN, EMPLEADO
- DELETE /api/productos/**: solo ADMIN
- GET /api/categorias/**: ADMIN, EMPLEADO, CLIENTE
- POST /api/categorias/**: ADMIN, EMPLEADO
- PUT /api/categorias/**: ADMIN, EMPLEADO
- DELETE /api/categorias/**: solo ADMIN
- /api/inventario/**: ADMIN, EMPLEADO
- /api/detalle-ventas/**: ADMIN, EMPLEADO
- /api/carrito/**: ADMIN, CLIENTE
- /api/ventas/**: ADMIN, EMPLEADO, CLIENTE

## Proteccion contra amenazas comunes

Se implemento una validacion basica de entradas para rechazar contenido sospechoso asociado a:

- XSS con etiquetas script
- XSS con eventos onerror y onload
- Uso de javascript:
- Uso de iframe, img o svg sospechosos
- Patrones basicos de SQL Injection
- Instrucciones peligrosas como DROP TABLE

Tambien se valido que los endpoints protegidos no acepten solicitudes sin token JWT valido.

## Evidencias de pruebas

Las evidencias quedaron guardadas en la carpeta evidencias.

Archivos principales:

- evidencias/pruebas_jwt_roles.txt
- evidencias/pruebas_amenazas.txt

## Resultados de pruebas JWT y roles

- SIN TOKEN A /api/usuarios: HTTP 403
- ADMIN A /api/usuarios: HTTP 200
- EMPLEADO A /api/usuarios: HTTP 403
- CLIENTE A /api/usuarios: HTTP 403
- CLIENTE GET /api/productos: HTTP 200
- CLIENTE POST /api/productos: HTTP 403
- EMPLEADO GET /api/inventario: HTTP 200
- CLIENTE GET /api/inventario: HTTP 403

## Resultados de pruebas contra amenazas

- XSS script: HTTP 400
- XSS img onerror: HTTP 400
- SQL Injection login: HTTP 403
- DROP TABLE usuario: HTTP 400
- POST sin token JWT: HTTP 403
- Token invalido: HTTP 403

## Como ejecutar el proyecto

Compilar y ejecutar pruebas:

mvn clean test

Ejecutar la aplicacion:

mvn spring-boot:run

Probar endpoint publico:

curl -i http://localhost:8080/public/hola

Login de administrador:

curl -s -X POST http://localhost:8080/auth/login -H "Content-Type: application/json" -d '{"username":"admin","password":"admin123"}'

## Configuracion JWT

El secreto JWT se define en application.properties usando variable de entorno con valor por defecto:

app.jwt.secret=${JWT_SECRET:ClaveSuperSeguraParaJwtMinimarketPlus2026ClaveSuperSegura}
app.jwt.expiration=3600000

Para un entorno productivo se recomienda definir JWT_SECRET desde el sistema operativo y no dejar secretos fijos en el codigo fuente.

## Estado final

El proyecto compila correctamente con BUILD SUCCESS.
