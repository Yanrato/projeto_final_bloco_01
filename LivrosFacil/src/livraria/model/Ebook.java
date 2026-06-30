package livraria.model;

public class Ebook extends Produto {

	private double tamanho;

	public Ebook(int id, String nome, double preco, int estoque, String descricao, double tamanho) {
		super(id, nome, preco, estoque, descricao);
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
		System.out.printf("║Tamanho do arquivo: %.2f ║%n", this.tamanho);

		
	}
	

	
}
