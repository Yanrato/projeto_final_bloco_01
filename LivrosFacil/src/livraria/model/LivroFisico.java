package livraria.model;

public class LivroFisico extends Produto {

	private Double peso;

	public LivroFisico(int id, String nome, double preco, int estoque, String descricao, Double peso) {
		super(id, nome, preco, estoque, descricao);
		this.peso = peso;
	}

	public Double getPeso() {
		return peso;
	}

	public void setPeso(Double peso) {
		this.peso = peso;
	}

	@Override
	public void visualizar() {
		super.visualizar();
		System.out.printf("║ Peso: %.2f ║%n", this.peso);

	}

}
