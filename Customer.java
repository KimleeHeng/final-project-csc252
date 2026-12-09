import java.util.ArrayList;

public class Customer {

    // Instance variables for the customer class
    private String name;
    private int customerID;
    ArrayList<Account> allAccounts = new ArrayList<>();

    // Constructor for instantiating Customer Objects
    public Customer(String name){
        this.name = name;
    }

    // Get and Set Methods for name value below
    public String getName(){
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    // Get and Set Methods for customerID value below
    public int getCustomerID(){
        return customerID;
    }
    public void setCustomerID(int randNum){
        this.customerID = randNum;
    }

//    public Account addAccount(){
//
//    }


    // testing toString Method
    public String toString(){
        String result = "Name: " + name + "\n" +
        "Customer ID: " + customerID + "\n";

        for(int x = 0; x < allAccounts.size(); x++){
            result += "Account Number: " + allAccounts.get(x).getAccountNumber();
        }
        return result + "\n";
    }

    // Private method to generate Customer ID
    // method is called upon when a customer is created via constructor






//    public void addAccount(Account accountNumber){
//
//    }
}
