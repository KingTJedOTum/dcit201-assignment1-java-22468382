# dcit201-assignment1-java-22468382
//# DCIT 201 Assignment 1

Name:  King Tei Jedidiah Otum
Student ID:  22468382
Repository:  https://github.com/KingTJedOTum/dcit201-assignment1-java-22468382.git

## Question 1: Encapsulation

### How to run
```
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output
```

Deposit successful. New balance: 1000.0
Deposit failed: invalid amount
Withdrawal successful. New balance: 500.0
Withdrawal failed: insufficient balance or invalid amount
Withdrawal failed: incorrect PIN
Transfer successful. New balance: 300.0
Transfer failed: insufficient balance or invalid amount
Transfer failed: incorrect PIN
PIN changed successfully
PIN change failed: incorrect PIN
PS              

```

### In your README
 There is no setBalance() because any code could use it to set any amount, skipping the PIN check, the daily limit and the transaction count.

There is no getPin() because anyone who could read the PIN could use it to withdraw or transfer the user's money.

If balance were public, another class could change it directly, for example wallet1.balance = -500;, which would leave a negative balance without any checks.


## Question 2: Inheritance

### How to run
```
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output
```
Reg: GT 1234-20 | Capacity: 30 | Route: Accra-Kumasi
Fare for 20 km: 21.0

Reg: GT 5678-20 | Capacity: 50 | Company: Star Bus Company
Fare for 20 km: 40.0

Reg: GT 9012-20 | Capacity: 40 | Company: Luxury Bus Company | Wi-Fi: true
Fare for 20 km: 67.5

Reg: GT 3456-20 | Capacity: 4 | A/C: true
Fare for 20 km: 39.6
```

### Class hierarchy
```
 Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus

### Compiler error
```
Taxi.java:26: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
public String getRegistrationNumber() {
              ^
  overridden method is final
1 error
```

 The error happens because getRegistrationNumber() is declared final in Vehicle, so subclasses cannot override it. This is useful because a taxi shouldn't be able to report a registration number different from its real one.

 ## Question 3: Polymorphism

**Run:** `cd q3-polymorphism`, then `javac *.java` and `java PayrollTest`

**Output:**
 
>> java PayrollTest
Total Payroll: GHS 1.500079001E8
Name: Alice, Staff ID: H001,Role: Hourly, Pay: 3200.00
Bonus (10%): GHS 320.0
Bonus (5%): GHS 160.0
Aliceworked160.0

Name: Bob, Staff ID: C001,Role: Commission, Pay: 150000000.10
Bonus (10%): GHS 1.500000001E7
Bonus (5%): GHS 7500000.005
Bobis a commission employee with a monthly salary of50000.0

Name: Charlie, Staff ID: I001,Role: Intern, Pay: 1200.00Bonus (10%): GHS 120.0
Bonus (5%): GHS 60.0
Charlieis an unknown type of employee

Name: David, Staff ID: H002,Role: Salaried, Pay: 3500.00Bonus (10%): GHS 350.0
Bonus (5%): GHS 175.0
Davidis an unknown type of employee


**Compile-time polymorphism:** The two overloaded methods in Payroll,
calculateBonus(Employee e) and calculateBonus(Employee e, double percent).
They share a name but have different parameters, so the compiler decides
which one to call from the arguments.

**Run-time polymorphism:** HourlyEmployee, CommissionEmployee and Intern
override methods from Employee, such as getRole() and calculatePay().
Java decides which version to run while the program is running, based on
the actual object.

**Why each employee prints the correct role:** The Employee[] type only
controls which methods can be called. Each element still refers to an
object of its own class, so when toString() calls getRole(), Java runs
that class's version (dynamic dispatch).

###mQuestion 4: Abstraction
run: cd q4-abstraction,javac *.java,java NotificationTest

Output:
SMS to 0241234567: Lectures start on Monday. (GHS 0.05)
Email to student@st.ug.edu.gh: Your assignment is due on Frid... (GHS 0.00)
Push to tok_abc12345: Lab moved to Room 2. (GHS 0.00)
FAILED: invalid SMS recipient: 12345
SMS to 0201234567: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... (GHS 0.10)
Total cost: GHS 0.15
--- Scheduling ---
SMS to 0241234567 scheduled for 2027-01-04 08:00
Email to student@st.ug.edu.gh scheduled for 2027-01-04 08:00
SMS to 0201234567 scheduled for 2027-01-04 08:00

Compiler Error:
NotificationTest.java:5: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("a", "b");
                         ^
1 error

### AI Statement
I used AI to help me better understand the assignment and alsocheck the errors in my code when i was typing and it also sharpened my read me answers
