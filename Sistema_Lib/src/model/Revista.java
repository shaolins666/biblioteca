package model;


public class Revista extends ItemBiblioteca{

    private String edicao;
    
    @Override
    public String getTipo() {
        return "Revista";
    }

    public Revista(String titulo, String autor) {
        super(titulo, autor);
        
    } 


    public String getEdicao() {
        return edicao;
    }

    public void setEdicao(String edicao) {
        this.edicao = edicao;
    }

    @Override
    public String toString() {
        return super.toString() + "\nEdição: " + edicao;
    }
    
}
