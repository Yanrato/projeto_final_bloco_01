package livraria.model;

import livraria.util.Cores;

public abstract class Produto {

	private int id;
	private String nome;
	private double preco;
	private int estoque;
	private String descricao;

	public Produto(int id, String nome, double preco, int estoque, String descricao) {

		this.id = id;
		this.nome = nome;
		this.preco = preco;
		this.estoque = estoque;
		this.descricao = descricao;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		this.preco = preco;
	}

	public int getEstoque() {
		return estoque;
	}

	public void setEstoque(int estoque) {
		this.estoque = estoque;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public void visualizar() {
		System.out.println(Cores.TEXT_YELLOW_BOLD);
		System.out.println("╔══════════════════════════════════════════════════════╗");
		System.out.println("║                                                      ║");
		System.out.println("║                  DADOS DO LIVRO                      ║");
		System.out.println("║                                                      ║");
		System.out.println("╠══════════════════════════════════════════════════════╣");
		System.out.printf("║ Nome: %s                                              ║%n", this.nome);
		System.out.printf("║ Descrição: %s                                         ║%n", this.descricao);
		System.out.printf("║ Preço: R$ %.2f                                        ║%n", this.preco);
		System.out.printf("║ Quantidade em Estoque: %d                             ║%n", this.estoque);
		System.out.printf("║ ID: %d                                                ║%n", this.id);
		System.out.println("╠══════════════════════════════════════════════════════╣");
		System.out.print(Cores.TEXT_RESET);
	}

}
