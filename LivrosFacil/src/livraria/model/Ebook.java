package livraria.model;

import livraria.util.Cores;

public class Ebook extends Produto {

	private double tamanho;

	public Ebook(int id, String nome, String descricao, double preco, int estoque, int tipo, double tamanho) {
		super(id, nome, descricao, preco, estoque, tipo);
		this.tamanho = tamanho;
	}

	public double getTamanho() {
		return tamanho;
	}

	public void setTamanho(double tamanho) {
		this.tamanho = tamanho;
	}

	@Override
	public void visualizar() {
		super.visualizar();
		System.out.printf(Cores.TEXT_YELLOW_BOLD + "║Tamanho do arquivo: %.2f %n", this.tamanho);
		System.out.println("╠══════════════════════════════════════════════════════╣");

	}

}
