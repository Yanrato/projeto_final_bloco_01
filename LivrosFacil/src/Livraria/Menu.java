package Livraria;

import java.util.InputMismatchException;
import java.util.Scanner;

import util.Cores;

public class Menu {

    static Scanner leia = new Scanner(System.in);

    public static void main(String[] args) {

        int opcao;

        while (true) {

            System.out.println(Cores.TEXT_YELLOW_BOLD);
            System.out.println("╔══════════════════════════════════════════════════════╗");
            System.out.println("║                                                      ║");
            System.out.println("║                 LIVRARIA LIVRO FÁCIL                 ║");
            System.out.println("║                                                      ║");
            System.out.println("╠══════════════════════════════════════════════════════╣");
            System.out.println("║  1 - Cadastrar Livro                                 ║");
            System.out.println("║  2 - Listar Livros                                   ║");
            System.out.println("║  3 - Buscar Livro por ID                             ║");
            System.out.println("║  4 - Atualizar Livro                                 ║");
            System.out.println("║  5 - Remover Livro                                   ║");
            System.out.println("║  6 - Buscar por Título                               ║");
            System.out.println("║  7 - Buscar por Autor                                ║");
            System.out.println("║  8 - Buscar por Categoria                            ║");
            System.out.println("║  9 - Comprar Livro                                   ║");
            System.out.println("║  0 - Sair                                            ║");
            System.out.println("╠══════════════════════════════════════════════════════╣");
            System.out.println("║ Digite a opção desejada:                             ║");
            System.out.println("╚══════════════════════════════════════════════════════╝");
            System.out.print(Cores.TEXT_RESET);

            try {
                opcao = leia.nextInt();
                leia.nextLine();
            } catch (InputMismatchException e) {
                opcao = -1;
                System.out.println(Cores.TEXT_RED_BOLD + "\nDigite um número inteiro entre 0 e 9!" + Cores.TEXT_RESET);
                leia.nextLine();
            }

            if (opcao == 0) {
                System.out.println("\nObrigado por utilizar a Livraria Livro Fácil!");
                sobre();
                leia.close();
                System.exit(0);
            }

            switch (opcao) {

            case 1:
                System.out.println("\nCadastrar Livro\n");
                keyPress();
                break;

            case 2:
                System.out.println("\nListar Livros\n");
                keyPress();
                break;

            case 3:
                System.out.println("\nBuscar Livro por ID\n");
                keyPress();
                break;

            case 4:
                System.out.println("\nAtualizar Livro\n");
                keyPress();
                break;

            case 5:
                System.out.println("\nRemover Livro\n");
                keyPress();
                break;

            case 6:
                System.out.println("\nBuscar Livro por Título\n");
                keyPress();
                break;

            case 7:
                System.out.println("\nBuscar Livro por Autor\n");
                keyPress();
                break;

            case 8:
                System.out.println("\nBuscar Livro por Categoria\n");
                keyPress();
                break;

            case 9:
                System.out.println("\nComprar Livro\n");
                keyPress();
                break;

            default:
                System.out.println(Cores.TEXT_RED_BOLD + "\nOpção Inválida!\n" + Cores.TEXT_RESET);
                keyPress();
                break;
            }

        }

    }

    public static void sobre() {
        System.out.println("\n*********************************************************");
        System.out.println("Projeto Desenvolvido por: Yan Ferreira");
        System.out.println("Projeto: Livraria Livro Fácil");
        System.out.println("GitHub: https://github.com/Yanrato");
        System.out.println("*********************************************************");
    }

    public static void keyPress() {
        System.out.println(Cores.TEXT_RESET + "\nPressione ENTER para continuar...");
        leia.nextLine();
    }

}