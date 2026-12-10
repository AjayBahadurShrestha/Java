class OverloadingMain {
    String name, address;
    int age, id;

    OverloadingMain(String name) {
        System.out.println("Constructor with name parameter");
        this.name = name;
    }

    OverloadingMain(String name, String address) {
        System.out.println("Constructor with name and address parameter");
        this.name = name;
        this.address = address;
    }

    OverloadingMain(String name, String address, int age) {
        System.out.println("Constructor with name, address and age parameter");
        this.name = name;
        this.address = address;
        this.age = age;
    }
}

class OverloadConstructor {
    public static void main(String... args) {

        OverloadingMain c1 = new OverloadingMain("Ajay");

        OverloadingMain c2 = new OverloadingMain(
                "Ajay",
                "Earth"
        );

        OverloadingMain c3 = new OverloadingMain(
                "Ajay",
                "Earth",
                21
        );
    }
}