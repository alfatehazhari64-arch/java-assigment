public class FullTimeEmployee extends Employee {

    private double bonus;

    public FullTimeEmployee(int id, String name, double basicSalary, double bonus) {
        super(id, name, basicSalary);
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return getBasicSalary() + bonus;
    }
}