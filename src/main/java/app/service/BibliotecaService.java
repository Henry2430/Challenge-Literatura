package app.service;

import app.db.Database;
import app.model.Autor;
import app.model.Libro;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BibliotecaService {

    public void guardarLibro(JsonObject libroJson) {
        try (Connection conn = Database.getConnection()) {
            JsonArray autoresJson = libroJson.getAsJsonArray("authors");
            JsonObject autorJson = autoresJson.get(0).getAsJsonObject();

            String nombreAutor = autorJson.get("name").getAsString();
            Integer nacimiento = autorJson.get("birth_year").isJsonNull() ? null : autorJson.get("birth_year").getAsInt();
            Integer fallecimiento = autorJson.get("death_year").isJsonNull() ? null : autorJson.get("death_year").getAsInt();

            // Insertar autor si no existe
            int autorId = insertarAutor(conn, new Autor(nombreAutor, nacimiento, fallecimiento));

            String titulo = libroJson.get("title").getAsString();
            JsonArray idiomas = libroJson.getAsJsonArray("languages");
            String idioma = idiomas.get(0).getAsString();

            if (!existeLibro(conn, titulo)) {
                insertarLibro(conn, new Libro(titulo, idioma, autorId));
                System.out.println("Libro guardado en la base de datos.");
            } else {
                System.out.println("El libro ya está registrado.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private int insertarAutor(Connection conn, Autor autor) throws SQLException {
        String sql = "INSERT OR IGNORE INTO autores(nombre, nacimiento, fallecimiento) VALUES(?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, autor.getNombre());
            ps.setObject(2, autor.getNacimiento());
            ps.setObject(3, autor.getFallecimiento());
            ps.executeUpdate();

            // Buscar ID
            try (Statement st = conn.createStatement()) {
                ResultSet rs = st.executeQuery("SELECT id FROM autores WHERE nombre = '" + autor.getNombre() + "'");
                if (rs.next()) return rs.getInt("id");
            }
        }
        return -1;
    }

    private void insertarLibro(Connection conn, Libro libro) throws SQLException {
        String sql = "INSERT INTO libros(titulo, idioma, autor_id) VALUES(?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, libro.getTitulo());
            ps.setString(2, libro.getIdioma());
            ps.setInt(3, libro.getAutorId());
            ps.executeUpdate();
        }
    }

    private boolean existeLibro(Connection conn, String titulo) throws SQLException {
        String sql = "SELECT COUNT(*) FROM libros WHERE titulo = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, titulo);
            ResultSet rs = ps.executeQuery();
            return rs.getInt(1) > 0;
        }
    }

    public void listarLibros() {
        try (Connection conn = Database.getConnection(); Statement st = conn.createStatement()) {
            ResultSet rs = st.executeQuery("SELECT l.titulo, l.idioma, a.nombre FROM libros l JOIN autores a ON l.autor_id = a.id");
            while (rs.next()) {
                System.out.printf("Título: %s | Idioma: %s | Autor: %s%n",
                        rs.getString("titulo"),
                        rs.getString("idioma"),
                        rs.getString("nombre"));
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void listarAutores() {
        try (Connection conn = Database.getConnection(); Statement st = conn.createStatement()) {
            ResultSet rs = st.executeQuery("SELECT * FROM autores");
            while (rs.next()) {
                System.out.printf("Autor: %s | Nacimiento: %s | Fallecimiento: %s%n",
                        rs.getString("nombre"),
                        rs.getObject("nacimiento"),
                        rs.getObject("fallecimiento"));
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void listarAutoresVivosEn(int year) {
        try (Connection conn = Database.getConnection(); Statement st = conn.createStatement()) {
            String sql = "SELECT * FROM autores WHERE nacimiento <= ? AND (fallecimiento IS NULL OR fallecimiento >= ?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, year);
                ps.setInt(2, year);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    System.out.println("Autor vivo en " + year + ": " + rs.getString("nombre"));
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void listarLibrosPorIdioma(String idioma) {
        try (Connection conn = Database.getConnection(); PreparedStatement ps =
                conn.prepareStatement("SELECT titulo FROM libros WHERE idioma = ?")) {
            ps.setString(1, idioma);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println("Libro en " + idioma + ": " + rs.getString("titulo"));
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }
}

