package livraria.repository;

import livraria.model.Produto;

public interface LivrariaRepository {
	
	public void listarLivros();
	public void cadastrar(Produto produto);
	public void procurarPorId(int id);
	public void atualizar(Produto produto );
	public void deletar(int id);
	

}
