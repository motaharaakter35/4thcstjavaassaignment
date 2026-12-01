class Student {
    String name;
    int id;

    Student(String n, int i) {
        name = n;
        id = i;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
    }

    public static void main(String[] args) {
        Student s1 = new Student("mim", 101);
        s1.display();
    }
}


