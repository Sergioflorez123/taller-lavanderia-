# Taller Lavandería - API REST

## Requisitos Previos

- Docker y Docker Compose instalados
- Java 21 instalado
- Maven instalado (o usar el wrapper incluido)

## Ejecutar la Base de Datos

```bash
docker-compose up -d
```

Esto iniciará PostgreSQL en el puerto 5432 con:
- Base de datos: `lavaderia`
- Usuario: `postgres`
- Contraseña: `postgres`

## Ejecutar la Aplicación Spring Boot

```bash
cd gestion
mvn spring-boot:run
```

La API estará disponible en: `http://localhost:8080`

## Importar Colección en Postman

1. Abrir Postman
2. Ir a **Import**
3. Seleccionar el archivo `TallerLavaderiaAPI.json`
4. La colección aparecerá en el panel izquierdo lista para probar

## Endpoints Disponibles

- `GET/POST /api/clientes` - Gestión de clientes
- `GET/POST /api/vehiculos` - Gestión de vehículos
- `GET/POST /api/tipos-servicio` - Catálogo de servicios
- `GET/POST /api/ordenes` - Órdenes de servicio
- `GET/POST /api/pagos` - Registro de pagos
