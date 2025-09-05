package polimorfismoEHerança;

public class Cachorro extends Animal{
	public Cachorro(String nome) {
		super(nome); // CHAMA O CONSTRUTOR DA SUPERCLASSE
	}
	
	@Override
	public void fazerSom() {
		super.fazerSom(); // CHAMA MÉTODO DA SUPERCLASSE
		System.out.println(nome+ " diz: Au au!");
	}
	
	public void abanarRabo() {
		System.out.println(nome+ " está abanando o rabo!");
	}
	
}
