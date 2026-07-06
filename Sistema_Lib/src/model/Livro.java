package model;


public class Livro extends ItemBiblioteca implements Emprestavel {

    private boolean emprestado;

    
public Livro(String titulo, String autor) {
        super(titulo, autor);
    
    }

    @Override
    public String getTipo() {
        return "Livro";
    }

    @Override
    public void emprestar() {
        emprestado = true;
    }

    @Override
    public void devolver() {
        emprestado = false;
    }

    @Override
    public boolean isEmprestado() {
        return emprestado;
    }


}
