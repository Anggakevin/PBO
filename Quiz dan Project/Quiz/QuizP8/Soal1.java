package QuizP8;

public class Soal1 {
	public static void main(String[] args) {
		Employee[] employees = {
			new Employee("Dono", "E001", 5_000_000),
			new Manager("Andi", "E002", 7_000_000, "IT"),
			new Developer("Lina", "E003", 6_000_000, "Java")
		};
		for (Employee e : employees) e.showDetails();
	}
}

// Hierarchical inheritance: Manager and Developer both inherit from Employee.
class Employee {
	String name, employeeId;
	double salary;

	Employee(String name, String employeeId, double salary) {
		this.name = name;
		this.employeeId = employeeId;
		this.salary = salary;
	}

	void showDetails() {
		System.out.printf("Employee: %s | ID: %s | Gaji: %.0f%n", name, employeeId, salary);
	}
}

class Manager extends Employee {
	String department;

	Manager(String name, String employeeId, double salary, String department) {
		super(name, employeeId, salary);
		this.department = department;
	}

	@Override void showDetails() {
		System.out.printf("Manager: %s | ID: %s | Gaji: %.0f | Departemen: %s%n", name, employeeId, salary, department);
	}
}

class Developer extends Employee {
	String language;

	Developer(String name, String employeeId, double salary, String language) {
		super(name, employeeId, salary);
		this.language = language;
	}

	@Override void showDetails() {
		System.out.printf("Developer: %s | ID: %s | Gaji: %.0f | Bahasa: %s%n", name, employeeId, salary, language);
	}
}