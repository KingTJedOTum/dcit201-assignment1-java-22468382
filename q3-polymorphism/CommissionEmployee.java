 

public class CommissionEmployee extends Employee {
    private double commissionRate;
    private double salesTotal;

    public CommissionEmployee(String name, String staffId,double commissionRate, double salesTotal ,double baseSalary) {
        super(name, staffId, baseSalary); // Monthly salary is not applicable for commission employees
        this.commissionRate = commissionRate;
        this.salesTotal = salesTotal;
    }
    public double getSalesTotal() {
        return salesTotal;
    }

    @Override
    public double calculatePay() {
        return super.calculatePay() + (commissionRate * salesTotal);
    }
    @Override
    public String getRole() {
        return "Commission";
    }
    
}
