import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Produto> lista = new ArrayList<>();

        int opcao;

        do {
            System.out.println("\n  MENU ");
            System.out.println("1  Cadastrar produto");
            System.out.println("2  Listar produtos");
            System.out.println("3  Ver valor total de um produto");
            System.out.println("0  Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("Preço: ");
                    double preco = sc.nextDouble();

                    System.out.print("Quantidade: ");
                    int quantidade = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Categoria: ");
                    String categoria = sc.nextLine();

                    Produto p = new Produto(nome, preco, quantidade, categoria);
                    lista.add(p);

                    System.out.println("Produto cadastrado!");
                    break;

                case 2:
                    for (Produto prod : lista) {
                        System.out.println("\n" + prod);
                    }
                    break;

                case 3:
                    System.out.print("Digite o índice do produto: ");
                    int i = sc.nextInt();

                    if (i >= 0 && i < lista.size()) {
                        System.out.println("Valor total: R$ " + lista.get(i).calcularValorTotal());
                    } else {
                        System.out.println("Índice inválido!");
                    }
                    break;

                case 0:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}