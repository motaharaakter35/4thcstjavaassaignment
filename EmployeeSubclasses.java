
class EmployeeBase28 {
    String name;
    double salary;

    EmployeeBase28(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

class Manager28 extends EmployeeBase28 {

    Manager28(String name, double salary) {
        super(name, salary);
    }
}

class Developer28 extends EmployeeBase28 {

    Developer28(String name, double salary) {
        super(name, salary);
    }
}

public class EmployeeSubclasses {
    public static void main(String[] args) {

        Manager28 m = new Manager28("Rahim", 50000);
        Developer28 d = new Developer28("Karim", 40000);

        System.out.println("Manager Details:");
        m.display();

        System.out.println();

        System.out.println("Developer Details:");
        d.display();
    }
}

