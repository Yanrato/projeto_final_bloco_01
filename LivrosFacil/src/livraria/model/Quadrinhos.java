package livraria.model;

public class Quadrinhos extends Produto {

	private int edicao;

	public Quadrinhos(int id, String nome, double preco, int estoque, String descricao, int edicao) {
		super(id, nome, preco, estoque, descricao);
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
		System.out.printf("║ Edição: %d ║%n", this.edicao);

	}


}
