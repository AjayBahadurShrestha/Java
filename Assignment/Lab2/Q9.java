public class Q9 {
    public static void main(String... args) {
        double tuition = 10000;   // RM10000 this year
 
        System.out.println("Year\tTuition (RM)");
        System.out.println("0\t" + String.format("%.2f", tuition));
 
        for (int year = 1; year <= 10; year++) {
            tuition = tuition * 1.05;   // increase by 5%
            System.out.println(year + "\t" + String.format("%.2f", tuition));
        }
 
        System.out.println("The tuition in ten years is RM" + String.format("%.2f", tuition));
    }
}
