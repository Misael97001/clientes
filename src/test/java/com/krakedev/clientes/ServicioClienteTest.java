package com.krakedev.clientes;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

import com.krakedev.clientes.entidades.Cliente;
import com.krakedev.clientes.servicios.ServicioCliente;

public class ServicioClienteTest {

	@Test
	public void testCrearCliente() {
		ServicioCliente servicio = new ServicioCliente();

		Cliente cliente = new Cliente("1723456789", "Jefferson", "Chiluisa", "jefferson@correo.com");

		Cliente resultado = servicio.crearCliente(cliente);

		assertEquals("1723456789", resultado.getCedula());
		assertEquals("Jefferson", resultado.getNombre());
		assertEquals("Chiluisa", resultado.getApellido());
		assertEquals("jefferson@correo.com", resultado.getEmail());
	}

	@Test
	public void testCrearClienteDuplicado() {
		ServicioCliente servicio = new ServicioCliente();

		Cliente cliente1 = new Cliente("1723456789", "Jefferson", "Chiluisa", "jefferson@correo.com");
		Cliente cliente2 = new Cliente("1723456789", "Carlos", "Perez", "carlos@correo.com");

		servicio.crearCliente(cliente1);

		Cliente resultado = servicio.crearCliente(cliente2);

		assertNull(resultado);
	}

	@Test
	public void testBuscarPorCedula() {
		ServicioCliente servicio = new ServicioCliente();

		Cliente cliente = new Cliente("0102030405", "Ana", "Lopez", "ana@correo.com");

		servicio.crearCliente(cliente);

		Cliente encontrado = servicio.buscarPorCedula("0102030405");

		assertEquals("Ana", encontrado.getNombre());
		assertEquals("ana@correo.com", encontrado.getEmail());
	}

	@Test
	public void testActualizarCliente() {
		ServicioCliente servicio = new ServicioCliente();

		Cliente cliente = new Cliente("1111111111", "Luis", "Mora", "luis@correo.com");
		servicio.crearCliente(cliente);

		Cliente actualizado = new Cliente("1111111111", "Luis Alberto", "Morales", "l.morales@correo.com");

		Cliente resultado = servicio.actualizar("1111111111", actualizado);

		assertEquals("Luis Alberto", resultado.getNombre());
		assertEquals("Morales", resultado.getApellido());
		assertEquals("l.morales@correo.com", resultado.getEmail());
	}

	@Test
	public void testEliminarCliente() {
		ServicioCliente servicio = new ServicioCliente();

		Cliente cliente = new Cliente("2222222222", "Maria", "Perez", "maria@correo.com");

		servicio.crearCliente(cliente);

		boolean eliminado = servicio.eliminar("2222222222");

		assertEquals(true, eliminado);
	}

	@Test
	public void testListarClientes() {
		ServicioCliente servicio = new ServicioCliente();

		Cliente cliente1 = new Cliente("123", "Juan", "Lopez", "juan@correo.com");
		Cliente cliente2 = new Cliente("456", "Pedro", "Mora", "pedro@correo.com");

		servicio.crearCliente(cliente1);
		servicio.crearCliente(cliente2);

		int cantidad = servicio.listar().size();

		assertEquals(2, cantidad);
	}
}