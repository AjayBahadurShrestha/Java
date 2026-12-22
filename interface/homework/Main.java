abstract class Employee {
    protected String employeeId;
    protected String name;
    protected double monthlySalary;

    Employee(String id, String n, double salary) {
        employeeId = id;
        name = n;
        monthlySalary = salary;
    }

    abstract String getRole();
}

interface Rewardable {
    void applyPerformanceBonus(int completedProjects);
}

class SoftwareDeveloper extends Employee implements Rewardable {

    private String primaryLanguage;
    private int yearsOfExperience;

    SoftwareDeveloper(String id, String n, double salary,
                      String language, int experience) {

        super(id, n, salary);

        primaryLanguage = language;
        yearsOfExperience = experience;
    }

    public String getPrimaryLanguage() {
        return primaryLanguage;
    }

    public void setPrimaryLanguage(String language) {
        primaryLanguage = language;
    }

    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(int experience) {
        yearsOfExperience = experience;
    }

    public String getRole() {
        return "Software Developer";
    }

    public void applyPerformanceBonus(int completedProjects) {

        if (completedProjects >= 5) {
            double increment = monthlySalary * 8 / 100;
            monthlySalary = monthlySalary + increment;

            System.out.println("Salary Increment: " + increment);
            System.out.println("New Salary: " + monthlySalary);
        } else {
            System.out.println("No bonus applied.");
        }
    }
}

public class Main {
    public static void main(String[] args) {

        SoftwareDeveloper s = new SoftwareDeveloper(
            "E111", "Ajay", 50000, "Python", 5
        );

        System.out.println("Employee ID: " + s.employeeId);
        System.out.println("Name: " + s.name);
        System.out.println("Role: " + s.getRole());
        System.out.println("Salary: " + s.monthlySalary);
        System.out.println("Language: " + s.getPrimaryLanguage());
        System.out.println("Experience: " + s.getYearsOfExperience());

        s.applyPerformanceBonus(5);
    }
}