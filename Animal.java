package polimorfismoEHerança;

public class Animal {

	protected String nome;
	protected final int patas = 4; // FINAL: NÚMERO NÃO PODE SER ALTERADO.

	public Animal(String nome) {

		this.nome = nome; // THIS REFERENCIA O PRÓPRIO OBJETO.

	}

	public void fazerSom() {
		System.out.println("O animal faz um som");
	}

	public final void dormir() { // FINAL: NÃO PODE SER SOBRESCRITO
		System.out.println(nome + " esta dormindo...");
	}

}
