# LiterAlura

Catálogo de libros interactivo que consume la API pública Gutendex para buscar y registrar libros y autores en una base de datos local.

## 🛠️ Tecnologías

- Java 17
- Spring Boot 3
- Spring Data JPA + Hibernate
- MySQL
- Maven

## ✅ Funcionalidades

- Búsqueda de libros por título consumiendo la API Gutendex
- Registro automático de libros y autores en base de datos
- Listado de libros registrados
- Listado de autores registrados
- Filtrado de autores vivos en un año determinado
- Listado de libros por idioma
- Prevención de duplicados en base de datos

## ⚙️ Configuración

### Variables de entorno requeridas

| Variable | Descripción |
|----------|-------------|
| `DB_URL` | URL de conexión a MySQL |
| `DB_USERNAME` | Usuario de la base de datos |
| `DB_PASSWORD` | Contraseña de la base de datos |

### Ejecución local

```bash
# Clonar el repositorio
git clone https://github.com/Leo-Rodriguez-S/literalura.git

# Configurar las variables de entorno
# Ejecutar con Maven
./mvnw spring-boot:run
```

## 📁 Estructura del proyecto

```
src/main/java/
├── model/          # Entidades Libro y Autor
├── repository/     # Interfaces Spring Data JPA
├── service/        # Consumo de API y conversión de datos
└── principal/      # Menú interactivo de la aplicación
```