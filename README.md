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

### AI Statement
I used AI to help me better understand the assignment and alsocheck the errors in my code when i was typing and it also sharpened my read me answers
