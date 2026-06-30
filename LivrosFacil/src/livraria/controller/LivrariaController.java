package livraria.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import livraria.model.Produto;
import livraria.repository.LivrariaRepository;

public class LivrariaController implements LivrariaRepository {

	int id = 0;

	private List<Produto> listaProdutos = new ArrayList<>();

	@Override
	public void listarLivros() {
		for (var produtos : listaProdutos) {
			produtos.visualizar();
		}
	}

	@Override
	public void cadastrar(Produto produto) {

		listaProdutos.add(produto);
		System.out.printf("O livro de id: %d foi criado com sucesso", produto.getId());

	}

	@Override
	public void procurarPorId(int id) {
		Optional<Produto> produtos = buscarNaCollection(id);

		if (produtos.isPresent())
			produtos.get().visualizar();
		else
			System.out.printf("O livro com Id %d, não foi encontrada!", id);
	}

	@Override
	public void atualizar(Produto produto) {

		for (int i = 0; i < listaProdutos.size(); i++) {

			Produto atual = listaProdutos.get(i);

			if (atual.getId() == produto.getId()) {

				listaProdutos.remove(i); 
				listaProdutos.add(i, produto); 

				System.out.printf("\nAtualizado ID %d com sucesso!\n", produto.getId());
				return;
			}
		}

		System.out.printf("\nID %d não encontrado!\n", produto.getId());
	}

	@Override
	public void deletar(int id) {
		Optional<Produto> buscaProduto = buscarNaCollection(id);

		if (buscaProduto.isPresent()) {
			if (listaProdutos.remove(buscaProduto.get()))
				System.out.printf("Livro %d excluido!", id);

		} else
			System.out.printf("Livro %d não foi encontrado", id);

	}

	public int gerarId() {
		return ++id;
	}

	public Optional<Produto> buscarNaCollection(int numero) {
		for (var livro : listaProdutos) {
			if (livro.getId() == numero)
				return Optional.of(livro);
		}
		return Optional.empty();
	}
}
