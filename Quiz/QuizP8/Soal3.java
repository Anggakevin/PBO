package QuizP8;

interface StudentRole {
	void study();
}

interface EmployeeRole {
	void work();
}

class Person {
	protected String name;

	public Person(String name) {
		this.name = name;
	}

	public void introduce() {
		System.out.println("Nama: " + name);
	}
}

// Java supports multiple inheritance through interfaces, not multiple classes.
class StudentEmployee extends Person implements StudentRole, EmployeeRole {
	public StudentEmployee(String name) {
		super(name);
	}

	@Override
	public void study() {
		System.out.println(name + " sedang makan.");
	}

	@Override
	public void work() {
		System.out.println(name + " sedang di duduk.");
	}
}

public class Soal3 {
	public static void main(String[] args) {
		StudentEmployee person = new StudentEmployee("Kevin");
		person.introduce();
		person.study();
		person.work();
	}
}
