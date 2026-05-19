package br.com.dsouza;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import br.com.dsouza.dao.IProdutoDAO;
import br.com.dsouza.dao.ProdutoDAO;
import br.com.dsouza.domain.Produto;

public class ProdutoTest {

	@Test
	public void cadastrarTest() throws Exception {

		IProdutoDAO dao = new ProdutoDAO();

		Produto produto = new Produto();
		produto.setCodigo("01");
		produto.setNome("Notebook");

		Integer qtd = dao.cadastrar(produto);

		assertTrue(qtd == 1);

		Produto produtoBD = dao.consultar(produto.getCodigo());

		assertNotNull(produtoBD);

		assertEquals(produto.getNome(), produtoBD.getNome());

		dao.excluir(produtoBD);
	}
}