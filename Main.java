package polimorfismoEHerança;

public class Main {
	public static void main(String[] args) {
		// CRIANDO O ARRAY DE ANIMAIS
		Animal[] animais = {
				
				new Cachorro("Rex"),
				new Gato("Mimi")
		};

		for (Animal a : animais) {
			a.fazerSom(); // POLIMORFISMO

			// DOWNCASTING PARA CHAMAR MÉTODOS ESPECÍFICOS
			if (a instanceof Cachorro) {
				((Cachorro) a).abanarRabo();
			} else if (a instanceof Gato) {
				((Gato) a).arranhar();
			}
			
			a.dormir(); // MÉTODO FINAL DA SUPERCLASSE
			System.out.println(a.nome+ " tem " + a.patas+ " patas.\n"); // FINAL + ATRIBUTO

		}
	}

}
