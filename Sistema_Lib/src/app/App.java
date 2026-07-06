import java.util.Scanner; // Importa Scanner para ler dados do teclado
import model.Biblioteca; // Importa a classe Biblioteca
import model.ItemBiblioteca; // Importa a classe ItemBiblioteca
import model.Livro; // Importa a classe Livro
import model.Revista; // Importa a classe Revista

public class App { // Cria a classe principal App

    public static void main(String[] args) { // Método principal do programa

        Scanner input = new Scanner(System.in); // Cria o leitor de dados do teclado
        Biblioteca biblioteca = new Biblioteca(); // Cria um objeto Biblioteca

        int opcao = -1; // Cria variável para guardar a opção do menu

        while (opcao != 0) { // Mantém o programa rodando enquanto a opção for diferente de zero

            System.out.println(); // Pula uma linha
            System.out.println("===== BIBLIOTECA ====="); // Exibe o título do menu
            System.out.println("1 - Novo Livro"); // Exibe opção 1
            System.out.println("2 - Nova Revista"); // Exibe opção 2
            System.out.println("3 - Listar Itens"); // Exibe opção 3
            System.out.println("4 - Buscar Item"); // Exibe opção 4
            System.out.println("5 - Remover Item"); // Exibe opção 5
            System.out.println("0 - Sair"); // Exibe opção 0
            System.out.print("Escolha uma opcao: "); // Solicita a opção do usuário

            opcao = input.nextInt(); // Lê a opção escolhida
            input.nextLine(); // Limpa o Enter do teclado

            if (opcao == 1) { // Verifica se o usuário escolheu cadastrar um livro

                System.out.print("Titulo: "); // Solicita o título
                String titulo = input.nextLine(); // Lê o título

                System.out.print("Autor: "); // Solicita o autor
                String autor = input.nextLine(); // Lê o autor

                Livro livro = new Livro(titulo, autor); // Cria o livro

                biblioteca.adicionarItem(livro); // Adiciona o livro à biblioteca

                System.out.println("Livro cadastrado com sucesso."); // Exibe mensagem

            } else if (opcao == 2) { // Verifica se o usuário escolheu cadastrar uma revista

                System.out.print("Titulo: "); // Solicita o título
                String titulo = input.nextLine(); // Lê o título

                System.out.print("Autor: "); // Solicita o autor
                String autor = input.nextLine(); // Lê o autor

                System.out.print("Edicao: "); // Solicita a edição
                String edicao = input.nextLine(); // Lê a edição

                Revista revista = new Revista(titulo, autor); // Cria a revista
                revista.setEdicao(edicao); // Define a edição

                biblioteca.adicionarItem(revista); // Adiciona a revista

                System.out.println("Revista cadastrada com sucesso."); // Exibe mensagem

            } else if (opcao == 3) { // Verifica se o usuário escolheu listar os itens

                System.out.println();
                System.out.println("===== LISTA DE ITENS =====");

                biblioteca.listarItens(); // Lista todos os itens

            } else if (opcao == 4) { // Verifica se o usuário escolheu buscar um item

                System.out.print("Digite o titulo: "); // Solicita o título
                String titulo = input.nextLine(); // Lê o título

                ItemBiblioteca item = biblioteca.buscarItem(titulo); // Busca o item

                if (item == null) { // Verifica se encontrou

                    System.out.println("Item nao encontrado.");

                } else {

                    System.out.println("Item encontrado:");
                    System.out.println(item);

                }

            } else if (opcao == 5) { // Verifica se o usuário escolheu remover um item

                System.out.print("Titulo: "); // Solicita o título
                String titulo = input.nextLine(); // Lê o título

                boolean removido = biblioteca.removerItem(titulo); // Remove o item

                if (removido) {

                    System.out.println("Item removido com sucesso.");

                } else {

                    System.out.println("Item nao encontrado.");

                }

            } else if (opcao == 0) { // Verifica se o usuário escolheu sair

                System.out.println("Encerrando biblioteca...");

            } else { // Caso a opção seja inválida

                System.out.println("Opcao invalida.");

            }

        }

        input.close(); // Fecha o Scanner

    }

}