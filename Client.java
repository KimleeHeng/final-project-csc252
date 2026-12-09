import java.util.Scanner;
public class Client {
    public static void main(String[] args){

        Scanner in = new Scanner(System.in);

        // Creates a new bank object, and gives it a name
        Bank kimleeBank = new Bank("Kimlee's Coolest Bank");

        // instantiating pre-existing CUSTOMERS within banking system
        kimleeBank.bankCustomerList.add(new Customer("Whitney"));
        kimleeBank.bankCustomerList.add(new Customer("Sheetal"));
        kimleeBank.bankCustomerList.add(new Customer("David"));
        kimleeBank.bankCustomerList.add(new Customer("Sharome"));
        // instantiating pre-existing EMPLOYEES within banking system
        kimleeBank.bankEmployeeList.add(new Employee("Tracy"));
        kimleeBank.bankEmployeeList.add(new Employee("Mike"));

        // Assigns a random 3 digit number to each customer object for their Customer ID
        kimleeBank.customerIDGenerator();

        // TESTING: Added a new bank account to a customer's (customer at index 0,1,2,3) allAccount arraylist
        kimleeBank.bankCustomerList.get(0).allAccounts.add(new Account("12345", kimleeBank.bankCustomerList.get(0)));
        kimleeBank.bankCustomerList.get(1).allAccounts.add(new Account("98765", kimleeBank.bankCustomerList.get(1)));
        kimleeBank.bankCustomerList.get(2).allAccounts.add(new Account("21679", kimleeBank.bankCustomerList.get(2)));
        kimleeBank.bankCustomerList.get(3).allAccounts.add(new Account("10293", kimleeBank.bankCustomerList.get(3)));

        listCustomers(kimleeBank);
    }

    public static void listCustomers(Bank bankInfo){
        System.out.println(bankInfo.bankCustomerList.get(0).toString());
        System.out.println(bankInfo.bankCustomerList.get(1).toString());
        System.out.println(bankInfo.bankCustomerList.get(2).toString());
        System.out.println(bankInfo.bankCustomerList.get(3).toString());

        System.out.println();
    }


}
