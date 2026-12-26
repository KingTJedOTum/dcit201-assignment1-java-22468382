// Name : King Tei Jedidiah Otum
// Student ID : 22468382
// Question 1
public class MoMoWallet {

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int  transactionCount;
    public static final double DAILY_LIMIT = 5000.0;


    public MoMoWallet( String ownerName, String phoneNumber, String pin ){
       if ( phoneNumber == null ||  !phoneNumber.matches("0\\d{9}") ){
             throw new IllegalArgumentException("Invalid phone number");
         }
       if (pin  == null || !pin.matches("\\d{4}")) {
    throw new IllegalArgumentException("Invalid pin");}
    
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }
}
        
    
    
    
    
    
    
    
    
    

















