package QuizP8;

public class Soal2 {
	protected String name;
	protected String color;

	public Soal2(String name, String color) {
		this.name = name;
		this.color = color;
	}

	public void showInfo() {
		System.out.println("Buah: " + name);
		System.out.println("Warna: " + color);
	}

	public static void main(String[] args) {
		Fruit mango = new Fruit("Mangga", "Kuning", "Rasanya manis dan berbiji satu.");
		Fruit strawberry = new Fruit("Stroberi", "Merah", "Rasanya manis sedikit asam.");

		mango.showInfo();
		System.out.println();
		strawberry.showInfo();
	}
}

// Multilevel inheritance: Soal2 -> FruitWithCharacteristic -> Fruit.
class FruitWithCharacteristic extends Soal2 {
	protected String characteristic;

	public FruitWithCharacteristic(String name, String color, String characteristic) {
		super(name, color);
		this.characteristic = characteristic;
	}
}

class Fruit extends FruitWithCharacteristic {
	public Fruit(String name, String color, String characteristic) {
		super(name, color, characteristic);
	}

	@Override
	public void showInfo() {
		super.showInfo();
		System.out.println("Ciri: " + characteristic);
	}
}