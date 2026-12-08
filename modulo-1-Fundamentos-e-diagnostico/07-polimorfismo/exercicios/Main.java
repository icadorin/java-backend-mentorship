import java.util.List;
import java.util.ArrayList;

public class Main {
	public static void main(String[] args) {
		List<Animal> animals = new ArrayList<>();

		animals.add(new Dog());
		animals.add(new Cat());

		for (Animal object : animals) {
			object.makeSound();
		}

		System.out.println("Dog 2 - Usando referência de Animal");

		Animal dog2 = new Dog();

		dog2.makeSound();

		// métodos da classe Dog não podem ser executados, pois a referência de dog2 é Animal que não possuí o métodoo bark()
		// dog2.bark();
		
		System.out.println("Mudando referência de Animal para Dog");

		//downcasting muda a referência do
		if (dog2 instanceof Dog) {
			Dog dogDowncasting = (Dog) dog2; // Downcast seguro
			dogDowncasting.bark();
		} else {
			System.out.println("Não é do tipo Dog");
		}

		// No java 21+
		if (dog2 instanceof Dog dogDowncasting) {
			dogDowncasting.bark();
		} else {
			System.out.println("Não é do tipo Dog");
		}
	}
}