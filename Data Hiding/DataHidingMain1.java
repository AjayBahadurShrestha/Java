class Human {
    private String name;
    private int age;

    Human(String name, int age) {
        
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return this.name;
    }

    public int getAge() {
        return this.age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void display() {
        System.out.println("Name: " + this.name);
        System.out.println("Age: " + this.age);
    }
}

class DataHidingMain1 {
    public static void main(String... args) {
        Human h1 = new Human("PCPS", 20);

        System.out.println(h1.getName());
        System.out.println(h1.getAge());

        h1.setName("LBEF");
		h1.setAge(28);
		
		
        System.out.println(h1.getName());
        System.out.println(h1.getAge());
    }
}