import java.util.ArrayList;
import java.util.Random;
public class Bank {
    //
    private String name;

    // When a new Bank object is made, the following arraylists are created
    ArrayList<Account> bankAccountList = new ArrayList<>();
    // Arraylist containing CUSTOMER OBJECTS
    ArrayList<Customer> bankCustomerList = new ArrayList<>();
    // Arraylist containing EMPLOYEE OBJECTS
    ArrayList<Employee> bankEmployeeList = new ArrayList<>();

    // Random object for generating new Customer IDs, Account Numbers and Employee IDs
    Random rand = new Random();

    // Bank Class constructor
    public Bank(String name){
        this.name = name;
    }

        // method for generating random customer ID numbers for every customer object within bankCustomerList
    public void customerIDGenerator(){
        for(int counter = 0; counter < bankCustomerList.size(); counter++){
            int randNum;
            boolean isTaken;
            do{
                isTaken = false;
                randNum = rand.nextInt(900) + 100;

                for(int inner = 0; inner < counter; inner++){
                    if(randNum == bankCustomerList.get(inner).getCustomerID()){
                        isTaken = true;
                    }
                }
            }
            while(isTaken == true);
            bankCustomerList.get(counter).setCustomerID(randNum);
        }
    }
    // duplicate ID Checker
    // going through each ID, and stores it in currentID
    //
    private void duplicateIDChecker(ArrayList<Customer> bankCustomerList){
        for(int counter = 0; counter < bankCustomerList.size(); counter++){
            int currentID = bankCustomerList.get(counter).getCustomerID();

            for(int i = 0; i < bankCustomerList.size(); i++){
                int testerID = bankCustomerList.get(i+1).getCustomerID();
                if(currentID == testerID){
                    bankCustomerList.get(counter).setCustomerID(rand.nextInt(1000));
                }
            }
        }
    }

}
