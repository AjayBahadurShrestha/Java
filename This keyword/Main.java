/*create a class name person having instance variable name, age, contact and email. Create two subclass name, doctor and teacher having instance 
variable name designation experience and salary. Use encapsulation concept and  tostring method to display method*/

class Person {
    private String name;
    private int age;
    private String contact;
    private String email;

    Person(String n, int a, String c, String e) {
        name = n;
        age = a;
        contact = c;
        email = e;
    }

    public String toString() {
        return "Name: " + name + "\nAge: " + age;
    }
}

class Doctor extends Person {
    private String designation;
    private int experience;
    private double salary;

    Doctor(String n, int a, String c, String e,
           String d, int ex, double s) {
        super(n, a, c, e);
        designation = d;
        experience = ex;
        salary = s;
    }

    public String toString() {
        return super.toString() +
               "\nDesignation: " + designation +
               "\nExperience: " + experience +
               "\nSalary: " + salary;
    }
}

class Teacher extends Person {
    private String designation;
    private int experience;
    private double salary;

    Teacher(String n, int a, String c, String e,
            String d, int ex, double s) {
        super(n, a, c, e);
        designation = d;
        experience = ex;
        salary = s;
    }

    public String toString() {
        return super.toString() +
               "\nDesignation: " + designation +
               "\nExperience: " + experience +
               "\nSalary: " + salary;
    }
}

public class Main {
    public static void main(String[] args) {
        Doctor d = new Doctor("Ram", 40, "98", "ram@gmail.com",
                              "Surgeon", 10, 50000);

        Teacher t = new Teacher("Sita", 35, "97", "sita@gmail.com",
                                "Lecturer", 8, 40000);

        System.out.println(d);
        System.out.println();
        System.out.println(t);
    }
}