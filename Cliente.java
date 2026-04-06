package Exercicios_POO;

import java.util.Scanner;

public class Cliente {
	Scanner sc = new Scanner(System.in);

	double vp, vt;

	private String nomeCliente;
	private int codigoCliente;
	private int cepCliente;
	private double rendaCliente;
	private int telefoneCliente;

	public Cliente(String nomeCliente, int codigoCliente, int cepCliente, double rendaCliente, int telefoneCliente) {
		super();
		this.nomeCliente = nomeCliente;
		this.codigoCliente = codigoCliente;
		this.cepCliente = cepCliente;
		this.rendaCliente = rendaCliente;
		this.telefoneCliente = telefoneCliente;
	}

	public Scanner getSc() {
		return sc;
	}

	public void setSc(Scanner sc) {
		this.sc = sc;
	}

	public double getVp() {
		return vp;
	}

	public void setVp(double vp) {
		this.vp = vp;
	}

	public double getVt() {
		return vt;
	}

	public void setVt(double vt) {
		this.vt = vt;
	}

	public String getNomeCliente() {
		return nomeCliente;
	}

	public void setNomeCliente(String nomeCliente) {
		this.nomeCliente = nomeCliente;
	}

	public int getCodigoCliente() {
		return codigoCliente;
	}

	public void setCodigoCliente(int codigoCliente) {
		this.codigoCliente = codigoCliente;
	}

	public int getCepCliente() {
		return cepCliente;
	}

	public void setCepCliente(int cepCliente) {
		this.cepCliente = cepCliente;
	}

	public double getRendaCliente() {
		return rendaCliente;
	}

	public void setRendaCliente(double rendaCliente) {
		this.rendaCliente = rendaCliente;
	}

	public int getTelefoneCliente() {
		return telefoneCliente;
	}

	public void setTelefoneCliente(int telefoneCliente) {
		this.telefoneCliente = telefoneCliente;
	}

	public double valor(double vt) {
		System.out.println("\nO valor de cada produto deve ser inserido individualmente."
				+ "\nPara finalizar entre com 0 ou número negativo...");
		do {
			System.out.println("\nEntre com o valor do produto: ");
			vp = sc.nextDouble();
			vt += vp;
		} while (vp > 0.0);

		return vt;
	}

	public String getInfo() {
		String info = nomeCliente + "\t\t\t" + codigoCliente + "\n" + cepCliente + "\n" + rendaCliente + "\n"
				+ telefoneCliente;
		return info;
	}

	public void compra() {
		System.out.printf("\nTotal: %.2f\n", valor(0.0));
	}
}
