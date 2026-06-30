package livraria.model;

import livraria.util.Cores;

public class Quadrinhos extends Produto {

	private int edicao;

	public Quadrinhos(int id, String nome, String descricao, double preco, int estoque,int tipo, int edicao) {
		super(id, nome, descricao, preco, estoque, tipo);
		this.edicao = edicao;

	}

	public int getEdicao() {
		return edicao;
	}

	public void setEdicao(int edicao) {
		this.edicao = edicao;
	}

	@Override
	public void visualizar() {
		super.visualizar();
		System.out.printf(Cores.TEXT_YELLOW_BOLD + "║ Edição: %d ║%n", this.edicao);
		System.out.println("╠══════════════════════════════════════════════════════╣");

	}


}
