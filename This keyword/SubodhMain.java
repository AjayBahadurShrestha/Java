class Subodh {
    public void marry() {
        System.out.println("You must marry Katrina...");
    }
}

class Subodh1 extends Subodh {
    public void marry(String name) {
        System.out.println("I must marry Aishwarya...");
    }
}

class SubodhMain {
    public static void main(String... args) {
        Subodh1 s1 = new Subodh1();

        s1.marry();
        s1.marry("Kajol");
    }
}