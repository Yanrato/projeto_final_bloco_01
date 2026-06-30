package livraria.model;

import livraria.util.Cores;

public class LivroFisico extends Produto {

	private double peso;

	public LivroFisico(int id, String nome, String descricao, double preco, int estoque,int tipo, double peso) {
		super(id, nome, descricao, preco, estoque, tipo);
		this.peso = peso;
	}
 
	public double getPeso() {
		return peso;
	}

	public void setPeso(Double peso) {
		this.peso = peso;
	}

	@Override
	public void visualizar() {
		super.visualizar();
		System.out.printf(Cores.TEXT_YELLOW_BOLD + "║ Peso: %.2f %n", this.peso);
		System.out.println("╠══════════════════════════════════════════════════════╣");

	}

}
