package model;

import java.util.ArrayList;

public class Biblioteca {

    private ArrayList<ItemBiblioteca> itens;

    public Biblioteca() {
        itens = new ArrayList<>();
    }

    // Adicionar item
    public void adicionarItem(ItemBiblioteca item) {
        itens.add(item);
    }

    // Listar todos os itens
    public void listarItens() {
        if (itens.isEmpty()) {
            System.out.println("Nenhum item cadastrado.");
            return;
        }

        for (ItemBiblioteca item : itens) {
            System.out.println(item);
            System.out.println("-------------------------");
        }
    }

    // Buscar pelo título
    public ItemBiblioteca buscarItem(String titulo) {
        for (ItemBiblioteca item : itens) {
            if (item.getTitulo().equalsIgnoreCase(titulo)) {
                return item;
            }
        }
        return null;
    }

    // Remover pelo título
    public boolean removerItem(String titulo) {
        ItemBiblioteca item = buscarItem(titulo);

        if (item != null) {
            itens.remove(item);
            return true;
        }

        return false;
    }
}