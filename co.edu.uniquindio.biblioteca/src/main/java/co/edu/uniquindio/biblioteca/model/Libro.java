package co.edu.uniquindio.biblioteca.model;

public class Libro {
    private String nombre;
    private String autor;
    private String editorial;
    private int anioPublicacion;
    private String isbn;

    public Libro() {

    }

    public Libro(String nombre,
                 String autor,
                 String editorial,
                 int anioPublicacion,
                 String isbn) {
        this.nombre = nombre;
        this.autor = autor;
        this.editorial = editorial;
        this.anioPublicacion = anioPublicacion;
        this.isbn = isbn;
    }

    public static void setAniopublicacion(String number) {
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getAutor() {
        return autor;
    }
    public void setAutor(String autor) {
        this.autor = autor;
    }
    public int getAnioPublicacion() {
        return anioPublicacion;
    }
    public void setAnioPublicacion(int anioPublicacion) {
        this.anioPublicacion = anioPublicacion;
    }
    public String getEditorial() {
        return editorial;
    }
    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }
    public String getIsbn() {
        return isbn;}

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }


    @Override
    public String toString() {
        return "Libro{" +
                "autor='" + autor + '\'' +
                ", editorial='" + editorial + '\'' +
                ", anioPublicacion=" + anioPublicacion +
                ", isbn='" + isbn + '\'' +
                ", nombre='" + nombre + '\'' +
                '}';
    }

}

