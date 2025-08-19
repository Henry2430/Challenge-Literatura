package app.model;

public class Libro {
    private int id;
    private String titulo;
    private String idioma;
    private int autorId;

    public Libro(String titulo, String idioma, int autorId) {
        this.titulo = titulo;
        this.idioma = idioma;
        this.autorId = autorId;
    }

    public String getTitulo() { return titulo; }
    public String getIdioma() { return idioma; }
    public int getAutorId() { return autorId; }
}
