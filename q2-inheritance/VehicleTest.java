// Name : King Tei Jedidiah Otum
// Student ID : 22468382
// Question 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[]vehicles ={
            new Trotro ("GT 1234-20", 30, 5.0, "Accra-Kumasi"),
            new IntercityBus ("GT 5678-20", 50, 10.0, "Star Bus Company"),
            new VipBus ("GT 9012-20", 40, 15.0, "Luxury Bus Company", true),
            new Taxi ("GT 3456-20",3.0, true)
             };

            for (Vehicle vehicle : vehicles) {
        System.out.println(vehicle.getDetails());
        System.out.println("Fare for 20 km: " + vehicle.calculateFare(20));
        System.out.println();
    }
        
    }
     
}
