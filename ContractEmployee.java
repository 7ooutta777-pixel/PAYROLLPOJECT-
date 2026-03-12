 public class ContractEmployee extends Employee {
    private double fixedContractFee;
    private double bonus;

    public ContractEmployee(String name, int id, Department department, double fixedContractFee, double bonus) {
        super(name, id, department);
        this.fixedContractFee = fixedContractFee;
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return fixedContractFee + bonus;
    }

    // Getters and Setters
    public double getFixedContractFee() {
        return fixedContractFee;
    }

    public void setFixedContractFee(double fixedContractFee) {
        this.fixedContractFee = fixedContractFee;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }
}