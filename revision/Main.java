// 3. Write a Java program to create a class known as "BankAccount" with methods called deposit() and withdraw(). Create a subclass called SavingsAccount that overrides the withdraw() method to prevent withdrawals if the account balance falls below one hundred. 

 class Bank {

  protected double balance;

  public Bank(double balance){
    this.balance = balance;
  }


  //deposit method
  public void deposit(double amount){
    balance = balance + amount;
    System.out.println("Deposited: "+amount);
    System.out.println("New balance: " +balance);

  }

  //withdraw
  public void withdraw(double amount){
    if (amount <= balance){
        balance = balance - amount;
        System.out.println("Withdrawn: "+amount);
        System.out.println("Remainig balance: "+balance);
    }
    else {
        System.out.println("Insufficent balance");
    }
  }

}



//child class
class Savings extends Bank {
    public Savings(double balance){
        super(balance);
    }

    @Override 
    public void withdraw(double amount){
        if (balance - amount >= 100){
            balance = balance - amount;
            System.out.println("withdrawn: "+amount);
            System.out.println("remaining balance: "+balance);
        }
        else {
            System.out.println("Withdrawn denied, minimum balance of 100 must be maintained");
        }
    }

}
public class Main {
     public static void main(String [] args){
        Savings account = new Savings(10000);
        account.deposit(200);
        account.withdraw(500);
        account.withdraw(2000);

    }

}
