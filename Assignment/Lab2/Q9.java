public class Q9 {
    public static void main(String... args) {
        double tuition = 10000;

        for (int i = 1; i <= 10; i++) {
            tuition = tuition * 1.05;
        }

        System.out.println("Tuition after 10 years = RM " + tuition);
    }
}