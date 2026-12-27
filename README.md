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

### AI Statement
I used AI to help me better understand the assignment and alsocheck the errors in my code when i was typing and it also sharpened my read me answers
