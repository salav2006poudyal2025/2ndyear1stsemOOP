package tutorial1128;

//Class representing a bank account with encapsulated fields
class BankAccount {

 // Private attributes (encapsulation)
 private int accountNumber;
 private int balance;

 // Constructor to initialize account number
 public BankAccount(int accountNumber) {
     this.accountNumber = accountNumber;
 }

 // Getter for accountNumber
 public int getAccountNumber() {
     return accountNumber;
 }

 // Setter for accountNumber (optional – usually account numbers are not changed)
 public void setAccountNumber(int accountNumber) {
     this.accountNumber = accountNumber;
 }

 // Getter for balance
 public int getBalance() {
     return balance;
 }

 // Setter for balance
 public void setBalance(int balance) {
     this.balance = balance;
 }

 // Method to deposit money into the account
 public void deposit(double amount1) {
     if (amount1 < 0) {
         System.out.println("Invalid amount!");
     } else {
         this.balance += amount1;
         System.out.println("The amount " + amount1 + " is deposited! New balance: " + balance);
     }
     System.out.println();
 }

 // Method to withdraw money from the account
 public void withdraw(double amount2) {
     if (amount2 > 0 && amount2 <= balance) {
         this.balance -= amount2;
         System.out.println("The amount " + amount2 + " is withdrawn! New balance: " + balance);
     } else {
         System.out.println("Insufficient balance!");
     }
     System.out.println();
 }
}

public class Encapsulation {
 public static void main(String[] args) {

     // Object creation using constructor
     BankAccount bank = new BankAccount(10110001);

     // Displaying account number using getter
     System.out.println("Account number: " + bank.getAccountNumber());

     // Setting initial balance
     bank.setBalance(10000);

     // Deposit and withdraw operations
     bank.deposit(1000);
     bank.withdraw(1000);
 }
}


/*package tutorial1128;

//The BankAccount class is declared as final, meaning it cannot be extended
final class BankAccount {

 // Private attributes (encapsulation)
 private final int accountNumber; // final: cannot be changed after initialization
 private int balance;             // balance can be updated

 // Constructor to initialize the account number
 public BankAccount(int accountNumber) {
     this.accountNumber = accountNumber;
 }

 // Getter for accountNumber
 public int getAccountNumber() {
     return accountNumber;
 }

 // Getter for balance
 public int getBalance() {
     return balance;
 }

 // Setter for balance
 public void setBalance(int balance) {
     this.balance = balance;
 }

 // Method to deposit money into the account
 public void deposit(double amount1) {
     if (amount1 < 0) {
         System.out.println("Invalid amount!");
     } else {
         this.balance += amount1;
         System.out.println("The amount " + amount1 + " is deposited! New balance: " + balance);
     }
     System.out.println();
 }

 // Method to withdraw money from the account
 public void withdraw(double amount2) {
     if (amount2 > 0 && amount2 <= balance) {
         this.balance -= amount2;
         System.out.println("The amount " + amount2 + " is withdrawn! New balance: " + balance);
     } else {
         System.out.println("Insufficient balance!");
     }
     System.out.println();
 }
}

public class Encapsulation {
 public static void main(String[] args) {

     // Creating a BankAccount object
     BankAccount bank = new BankAccount(10110001);

     // Displaying account number
     System.out.println("Account number: " + bank.getAccountNumber());

     // Setting initial balance
     bank.setBalance(10000);

     // Making deposit and withdrawal transactions
     bank.deposit(1000);
     bank.withdraw(1000);
 }
}
*/
