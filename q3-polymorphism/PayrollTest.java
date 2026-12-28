

public class PayrollTest {
   
   
    public static void main(String[] args) {
        Employee[] staff = new Employee[4];
        staff[0] = new HourlyEmployee("Alice", "H001", 20, 160);
        staff[1] = new CommissionEmployee("Bob", "C001", 3000,50000,0.10);
        staff[2] = new Intern("Charlie", "I001");
        staff[3] = new Employee("David", "H002",3500);

        System.out.println("Total Payroll: GHS " + Payroll.totalPayroll(staff));

        for (Employee e : staff) {
            System.out.println(e);
            System.out.println("Bonus (10%): GHS " + Payroll.calculateBonus(e));
            System.out.println("Bonus (5%): GHS " + Payroll.calculateBonus(e, 5));
            Payroll.describe(e);
            System.out.println();
        }
    }
}
