class A {
    String name, address;
    int age;

    A(String name, int age, String address) {
        this.name = name;
        this.age = age;
        this.address = address;
    }
}

class B extends A {
    String name, college;
    int age;

    B(String name1, int age1, String address,
      String name, int age, String college) {

        super(name1, age1, address);

        this.name = name;
        this.age = age;
        this.college = college;
    }

    public void display() {
        System.out.println("Name of Parent: " + super.name);
        System.out.println("Age of Parent: " + super.age);
        System.out.println("Address of Parent: " + super.address);

        System.out.println("Name of Child: " + this.name);
        System.out.println("Age of Child: " + this.age);
        System.out.println("College of Child: " + this.college);
    }
}

class ThisUsage {
    public static void main(String... args) {
        B b1 = new B("Ajay", 21, "Kathmandu",
                     "Kaushal", 18, "LBEF");
        b1.display();
    }
}