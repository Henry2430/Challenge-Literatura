# Biblioteca con Java, SQLite y Gutendex API

Este es un proyecto en **Java 24**, desarrollado con **Maven** y utilizando **SQLite** como base de datos.  
La aplicación permite buscar libros en la API de [Gutendex](https://gutendex.com/), guardarlos en la base de datos y realizar diferentes consultas.

---

## Funcionalidades

- Buscar libro por título: el usuario ingresa el nombre de un libro y se busca en la API de Gutendex.  
- Guardar en base de datos: si el libro existe, se guarda en SQLite (evitando duplicados).  
- Listar libros registrados: muestra todos los libros guardados.  
- Listar autores registrados: muestra todos los autores guardados.  
- Listar autores vivos en un año: consulta los autores que estaban vivos en un año específico.  
- Listar libros por idioma: filtra libros registrados por idioma (`es`, `en`, `fr`, `pt`).  
- Manejo de errores:  
  - Si no se encuentra un libro en la API, muestra un mensaje de advertencia.  
  - No permite registrar el mismo libro dos veces.  

---

## Tecnologías utilizadas

- Java 24  
- Maven  
- SQLite (JDBC Driver: org.xerial)  
- Gutendex API (API pública de libros)  
- Gson (para parsear JSON)  

---

## Estructura del proyecto

├─ src/
 │   ├─ main/java/
 │   │   ├─ app/Main.java
 │   │   ├─ app/model/Libro.java
 │   │   ├─ app/model/Autor.java
 │   │   ├─ app/db/Database.java
 │   │   ├─ app/service/BibliotecaService.java
 │   │   └─ app/api/GutendexApi.java
 └─ pom.xml
