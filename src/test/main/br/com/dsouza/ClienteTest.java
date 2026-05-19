/**
 * 
 */
package br.com.dsouza;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import br.com.dsouza.dao.ClienteDAO;
import br.com.dsouza.dao.IClienteDAO;
import br.com.dsouza.domain.Cliente;

/**
 * 
 */
public class ClienteTest {

	@Test
	public void cadastrarTest() throws Exception {

		IClienteDAO dao = new ClienteDAO();

		Cliente cliente = new Cliente();
		cliente.setCodigo("01");
		cliente.setNome("Daniel Souza");

		Integer qtd = dao.cadastrar(cliente);

		assertTrue(qtd == 1);

		Cliente clienteBD = dao.consultar(cliente.getCodigo());

		assertNotNull(clienteBD);
		assertNotNull(clienteBD.getId());

		assertEquals(cliente.getCodigo(), clienteBD.getCodigo());
		assertEquals(cliente.getNome(), clienteBD.getNome());

		Integer qtdDel = dao.excluir(clienteBD);

		assertNotNull(qtdDel);
	}

	@Test
	public void atualizarTest() throws Exception {

		IClienteDAO dao = new ClienteDAO();

		Cliente cliente = new Cliente();
		cliente.setCodigo("02");
		cliente.setNome("Daniel");

		dao.cadastrar(cliente);

		Cliente clienteBD = dao.consultar(cliente.getCodigo());

		clienteBD.setNome("Daniel Atualizado");

		Integer qtd = dao.atualizar(clienteBD);

		assertTrue(qtd == 1);

		Cliente clienteAtualizado = dao.consultar(cliente.getCodigo());

		assertEquals("Daniel Atualizado", clienteAtualizado.getNome());

		dao.excluir(clienteAtualizado);
	}

	@Test
	public void buscarTodosTest() throws Exception {

		IClienteDAO dao = new ClienteDAO();

		assertNotNull(dao.buscarTodos());
	}

	@Test
	public void excluirTest() throws Exception {

		IClienteDAO dao = new ClienteDAO();

		Cliente cliente = new Cliente();
		cliente.setCodigo("03");
		cliente.setNome("Pedro");

		dao.cadastrar(cliente);

		Cliente clienteBD = dao.consultar(cliente.getCodigo());

		Integer qtd = dao.excluir(clienteBD);

		assertTrue(qtd == 1);
	}
}
