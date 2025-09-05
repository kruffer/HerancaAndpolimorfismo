package polimorfismoEHerança;

public class Gato extends Animal{
	public Gato(String nome) {
		super(nome); // CHAMA O CONSTRUTOR DA SUPERCLASSE
	}
	
	@Override
	public void fazerSom() {
		super.fazerSom(); // CHAMA MÉTODO DA SUPERCLASSE
		System.out.println(nome+ " diz: Miau!");
	}
	
	public void arranhar() {
		System.out.println(nome+ " está arranhando!");
	}
	
}