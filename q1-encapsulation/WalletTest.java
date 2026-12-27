 // Name : King Tei Jedidiah Otum
// Student ID : 22468382
// Question 1


public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet wallet1 = new MoMoWallet("Alice", "0123456789", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Bob", "0987654321", "5678");

        // Test deposit
        System.out.println(wallet1.deposit(1000));  
        System.out.println(wallet1.deposit(-500));  

        // Test withdraw
        System.out.println(wallet1.withdraw(500, "1234")); 
        System.out.println(wallet1.withdraw(600, "1234"));  
        System.out.println(wallet1.withdraw(400, "0000"));  

        // Test transfer
        System.out.println(wallet1.transfer(wallet2, 200, "1234")); 
        System.out.println(wallet1.transfer(wallet2, 1000, "1234"));  
        System.out.println(wallet1.transfer(wallet2, 100, "0000"));  

        // Test change pin
        System.out.println(wallet1.changePin("1234", "4321"));  
        System.out.println(wallet1.changePin("0000", "1111"));  
    
       // Daily limit 
       System.out.println("Big deposit: " + wallet1.deposit(6000));
       System.out.println("Over daily limit: " + wallet1.withdraw(5000, "4321"));

        // Invalid phone number
        try {
    MoMoWallet bad = new MoMoWallet("Test", "276976", "1234");
} catch (IllegalArgumentException e) {
    System.out.println("Caught: " + e.getMessage());
}

        // Priinting one wallet per line
    System.out.println(wallet1);
    System.out.println(wallet2);
    
    
    
    }
}
