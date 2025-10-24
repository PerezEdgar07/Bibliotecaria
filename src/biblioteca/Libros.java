
package biblioteca;


public class Libros {

    
    private int codigo;
    private  String titulo;
    private String autor;
    private String genero;
    private EstadoLibros estado;
    //constructor

    public Libros(int codigo, String titulo, String autor, String genero, EstadoLibros estado) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
        this.estado = estado;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public EstadoLibros getEstado() {
        return estado;
    }

    public void setEstado(EstadoLibros estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Libros{" + "codigo=" + codigo + ", titulo=" + titulo + ", autor=" + autor + ", genero=" + genero + ", estado=" + estado + '}';
    }
    
}
