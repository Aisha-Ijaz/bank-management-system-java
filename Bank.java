class Bank{
//    properties
    String bankName;
    String userName;
    int accountNumber;
    String location;
    int balance;
    String accountType;

//    Methods
    void bankDetails(){
        System.out.println("Name: "+ userName);
        System.out.println("Account Number: "+ accountNumber);
        System.out.println("Balance: "+ balance);
    }
    void balance(){
        System.out.println("Your Balance is: "+ balance);
    }
    void deposit(int depositAmount){
        balance += depositAmount;
        System.out.println("Amount "+ depositAmount +" deposited to your account successfully!");
        System.out.println("Your current Balance is: "+ balance);
    }
    void withdraw(int withdrawAmount){
        if (withdrawAmount <= balance) {
            balance -= withdrawAmount;
            System.out.println(withdrawAmount + " withdrawn.");
            System.out.println("Your current Balance is: "+ balance);
        } else {
            System.out.println("Insufficient balance!");
        }
    }
    void transfer(int transferAmount){
        if (transferAmount <= balance) {
            balance -= transferAmount;
            System.out.println("Amount " +transferAmount + " transfer from your account successfully.");
            System.out.println("Your current Balance is: "+ balance);
        } else {
            System.out.println("Insufficient balance!");
        }
    }
    static void showBankPolicy() {
        System.out.println("Bank Policy: ");
        System.out.println("1. Minimum balance must be 100 PKR.");
        System.out.println("2. Daily withdrawal limit is 50,000 PKR.");
        System.out.println("3. Deposits can be made anytime during banking hours.");
        System.out.println("4. Transfer charges may apply depending on the amount.");
    }

}



public class classes {
    public static void main(String[] Args){
//        object 1
        Bank b1 = new Bank();
        b1.userName = "Aisha";
        b1.balance = 20000;
        b1.deposit(500);

        System.out.println("----------------------------------");

//        object 2
        Bank b2 = new Bank();
        b2.userName = "Ali";
        b2.accountNumber = 1234;
        b2.balance = 5000;
        b2.bankDetails();

        System.out.println("----------------------------------");
//        object 3
        Bank b3 = new Bank();
        b3.userName = "Huma Amber";
        b3.balance= 1000;
        b3.transfer(500);

    }
}
