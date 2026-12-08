public class Dog extends Animal {
	
	@Override
	public void makeSound() {
		System.out.println("Au Au");
	}

	public void bark() {
		System.out.println("O cachorro está latindo");
	}
}