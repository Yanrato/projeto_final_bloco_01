package livraria;

import java.util.InputMismatchException;
import java.util.Optional;
import java.util.Scanner;

import livraria.controller.LivrariaController;
import livraria.model.Ebook;
import livraria.model.LivroFisico;
import livraria.model.Produto;
import livraria.model.Quadrinhos;
import livraria.util.Cores;

public class Menu {

	private static Scanner leia = new Scanner(System.in);
	private static LivrariaController livrariaController = new LivrariaController();

	public static void main(String[] args) {

		int opcao;
		livrosteste();

		while (true) {

			System.out.println(Cores.TEXT_YELLOW_BOLD);
			System.out.println("╔══════════════════════════════════════════════════════╗");
			System.out.println("║                 LIVRARIA LIVRO FÁCIL                 ║");
			System.out.println("╠══════════════════════════════════════════════════════╣");
			System.out.println("║  1 - Cadastrar Livro                                 ║");
			System.out.println("║  2 - Listar Livros                                   ║");
			System.out.println("║  3 - Buscar Livro por ID                             ║");
			System.out.println("║  4 - Atualizar Livro                                 ║");
			System.out.println("║  5 - Remover Livro                                   ║");
			System.out.println("║  0 - Sair                                            ║");
			System.out.println("╚══════════════════════════════════════════════════════╝");
			System.out.println("Digite a opcao desejada: ");
			System.out.print(Cores.TEXT_RESET);

			try {
				opcao = leia.nextInt();
				leia.nextLine();
			} catch (InputMismatchException e) {
				opcao = -1;
				System.out.println(Cores.TEXT_RED_BOLD + "Digite um número válido!" + Cores.TEXT_RESET);
				leia.nextLine();
				continue;
			}

			if (opcao == 0) {
				System.out.println("Saindo...");
				sobre();
				leia.close();
				System.exit(0);
			}

			switch (opcao) {

			case 1:
				System.out.println("\nCadastrar Livro\n");
				cadastrarLivro();
				keyPress();
				break;

			case 2:
				System.out.println("\nListar Livros\n");
				listarLivros();
				keyPress();
				break;

			case 3:
				System.out.println("\nBuscar Livro por ID\n");
				buscarLivros();
				keyPress();
				break;

			case 4:
				System.out.println("\nAtualizar Livro\n");
				atualizarLivro();
				keyPress();
				break;

			case 5:
				System.out.println("\nRemover Livro\n");
				deletarLivro();
				keyPress();
				break;

			default:
				System.out.println("Opção inválida!");
				keyPress();
			}
		}
	}

	public static void cadastrarLivro() {

		System.out.println("Nome:");
		String nome = leia.nextLine();

		System.out.println("Descrição:");
		String descricao = leia.nextLine();

		System.out.println("Preço:");
		double preco = leia.nextDouble();

		System.out.println("Estoque:");
		int estoque = leia.nextInt();

		System.out.println("Tipo (1-Ebook | 2-Quadrinhos | 3-Livro Fisico):");
		int tipo = leia.nextInt();
		leia.nextLine();

		switch (tipo) {

		case 1 -> {
			System.out.println("Tamanho:");
			double tamanho = leia.nextDouble();
			leia.nextLine();

			livrariaController
					.cadastrar(new Ebook(livrariaController.gerarId(), nome, descricao, preco, estoque, tipo, tamanho));
		}

		case 2 -> {
			System.out.println("Edição:");
			int edicao = leia.nextInt();
			leia.nextLine();

			livrariaController.cadastrar(
					new Quadrinhos(livrariaController.gerarId(), nome, descricao, preco, estoque, tipo, edicao));
		}

		case 3 -> {
			System.out.println("Peso:");
			double peso = leia.nextDouble();
			leia.nextLine();

			livrariaController.cadastrar(
					new LivroFisico(livrariaController.gerarId(), nome, descricao, preco, estoque, tipo, peso));
		}

		default -> System.out.println("Tipo inválido!");
		}
	}

	public static void listarLivros() {
		livrariaController.listarLivros();
	}

	public static void buscarLivros() {

		System.out.println("ID:");
		int id = leia.nextInt();
		leia.nextLine();

		livrariaController.procurarPorId(id);
	}

	public static void atualizarLivro() {

		System.out.println("ID:");
		int numero = leia.nextInt();
		leia.nextLine();

		Optional<Produto> livro = livrariaController.buscarNaCollection(numero);

		if (livro.isPresent()) {

			String nome = livro.get().getNome();
			String descricao = livro.get().getDescricao();
			double preco = livro.get().getPreco();
			int estoque = livro.get().getEstoque();
			int tipo = livro.get().getTipo();

			System.out.printf("Nome atual: %s%nNovo nome (ENTER mantém): ", nome);
			String entradaN = leia.nextLine();
			nome = entradaN.isEmpty() ? nome : entradaN;

			System.out.printf("Descrição atual: %s%nNova descrição (ENTER mantém): ", descricao);
			String entradaD = leia.nextLine();
			descricao = entradaD.isEmpty() ? descricao : entradaD;

			System.out.printf("Preço atual: %.2f%nNovo preço (ENTER mantém): ", preco);
			String entradaP = leia.nextLine();
			preco = entradaP.isEmpty() ? preco : Double.parseDouble(entradaP.replace(",", "."));

			System.out.printf("Estoque atual: %d%nNovo estoque (ENTER mantém): ", estoque);
			String entradaE = leia.nextLine();
			estoque = entradaE.isEmpty() ? estoque : Integer.parseInt(entradaE);

			Produto p = livro.get();

			switch (tipo) {

			case 1 -> {
				if (p instanceof Ebook ebook) {

					System.out.printf("Tamanho atual: %.2f%nNovo tamanho (ENTER mantém): ", ebook.getTamanho());
					String entradaT = leia.nextLine();

					double tamanho = entradaT.isEmpty() ? ebook.getTamanho()
							: Double.parseDouble(entradaT.replace(",", "."));

					livrariaController.atualizar(new Ebook(numero, nome, descricao, preco, estoque, tipo, tamanho));
				}
			}

			case 2 -> {
				if (p instanceof Quadrinhos q) {

					System.out.printf("Edição atual: %d%nNova edição (ENTER mantém): ", q.getEdicao());
					String entradaEd = leia.nextLine();

					int edicao = entradaEd.isEmpty() ? q.getEdicao() : Integer.parseInt(entradaEd);

					livrariaController.atualizar(new Quadrinhos(numero, nome, descricao, preco, estoque, tipo, edicao));
				}
			}

			case 3 -> {
				if (p instanceof LivroFisico lf) {

					System.out.printf("Peso atual: %.2f%nNovo peso (ENTER mantém): ", lf.getPeso());
					String entradaPs = leia.nextLine();

					double peso = entradaPs.isEmpty() ? lf.getPeso() : Double.parseDouble(entradaPs.replace(",", "."));

					livrariaController.atualizar(new LivroFisico(numero, nome, descricao, preco, estoque, tipo, peso));
				}
			}
			}

		} else {
			System.out.println("Livro não encontrado!");
		}
	}

	public static void deletarLivro() {

		System.out.println("ID:");
		int numero = leia.nextInt();
		leia.nextLine();

		Optional<Produto> livro = livrariaController.buscarNaCollection(numero);

		if (livro.isPresent()) {

			System.out.println("Confirmar exclusão? (S/N)");
			String confirmacao = leia.nextLine();

			if (confirmacao.equalsIgnoreCase("S")) {
				livrariaController.deletar(numero);
			} else {
				System.out.println("Cancelado.");
			}

		} else {
			System.out.println("Livro não encontrado!");
		}
	}

	public static void sobre() {
		System.out.println("Projeto Livraria - Yan Ferreira");
		System.out.println("github: https://github.com/Yanrato");
	}

	public static void keyPress() {
		System.out.println("\nPressione ENTER...");
		leia.nextLine();
	}

	public static void livrosteste() {

		livrariaController
				.cadastrar(new Quadrinhos(livrariaController.gerarId(), "Pedro", "testequadrinho", 200.8, 6, 2, 1));

		livrariaController.cadastrar(new Ebook(livrariaController.gerarId(), "Paulo", "testeebook", 20.8, 4, 1, 44.7));

		livrariaController
				.cadastrar(new LivroFisico(livrariaController.gerarId(), "Pincher", "testelivro", 65.7, 30, 3, 330.0));
	}

}