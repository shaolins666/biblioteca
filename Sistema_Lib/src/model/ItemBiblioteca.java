package model;

public abstract class ItemBiblioteca {

    private String titulo;
    private String autor;

    public ItemBiblioteca(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    abstract String getTipo();

    @Override
    public String toString() {
        return "Título: " + titulo + "\nAutor: " + autor;
    }

    public boolean isEmprestado() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'isEmprestado'");
    }

}
