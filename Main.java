public class Main {
    public static void main(String[] args) {

        FullTimeEmployee emp1 =
            new FullTimeEmployee(1, "Ahmed", 200000, 50000);

        PartTimeEmployee emp2 =
            new PartTimeEmployee(2, "Ali", 40, 2000);

        System.out.println("Full Time Employee: " + emp1.getName());
        System.out.println("Salary: " + emp1.calculateSalary());

        System.out.println("Part Time Employee: " + emp2.getName());
        System.out.println("Salary: " + emp2.calculateSalary());
    }
}