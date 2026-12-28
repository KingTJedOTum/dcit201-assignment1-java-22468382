 public class HourlyEmployee extends Employee {

    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0); // Monthly salary is not applicable for hourly employees
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }
    // Override the calculatePay method to compute pay based on hourly rate and hours worked
    @Override
    public double calculatePay() {
         if(hoursWorked<= 160) {
            return hourlyRate * hoursWorked;
         } else {
            return 160 * hourlyRate + (hoursWorked - 160) * hourlyRate * 1.5;
         }
    }
    public double getHoursWorked() {
        return hoursWorked;
    }
    // Override the toString method to include hours worked and hourly rate
    @Override
    public String getRole() {
        return "Hourly";
    }
}
