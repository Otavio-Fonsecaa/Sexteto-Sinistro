package Exercicios_POO;

import Exercicios_POO.Cliente;

public class TestaCliente {
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Cliente cliente1 = new Cliente("Ana Oliveira", 218765, 1111111, 4000, 999999);
		System.out.println(cliente1.getInfo());
		cliente1.compra();

	}
}
