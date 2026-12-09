import java.util.ArrayList;
public class Account {
    String accountNumber;
    double balance;
    Customer owner;


    // This constructor is for opening an account
    public Account(String accountNumber, Customer accountOwner){
        this.accountNumber = accountNumber;
        this.owner = accountOwner;
        balance = 0;
    }

    public String getAccountNumber(){
        return accountNumber;
    }

    public void depositMoney(double amount){
        balance += amount;
    }

    public boolean withdrawMoney(double amount){
        boolean isAvail;
        if(amount < balance || amount > balance){
            isAvail = false;
        }
        else{
            isAvail = true;
        }
        return isAvail;
    }

    public double viewBalance(){
        return balance;
    }
}
