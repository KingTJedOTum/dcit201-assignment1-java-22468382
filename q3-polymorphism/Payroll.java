// Name : King Tei Jedidiah Otum
// Student ID : 22468382
// Question 3

public class Payroll {
    public static double totalPayroll(Employee[]staff){
        double total = 0;
        for(Employee e: staff){
            total += e.calculatePay();
        }
        return total;
    }
    public static double calculateBonus(Employee e){
        return e.calculatePay() * 0.10;
    }
    public static double calculateBonus(Employee e, double percent){
    return e.calculatePay() * percent / 100;
    }

   public static void describe(Employee e){
    if(e instanceof HourlyEmployee){
        System.out.println(e.getName() +"worked"+ ((HourlyEmployee)e).getHoursWorked() );
} 
    else if(e instanceof CommissionEmployee){
        System.out.println(e.getName() +"is a commission employee with a monthly salary of"+ ((CommissionEmployee)e).getSalesTotal() );
    }
    else{
        System.out.println(e.getName() +"is an unknown type of employee");
    }
   }
}
