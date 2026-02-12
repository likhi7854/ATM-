import  java.util.Scanner;
public  class Main{
    public static void main(String[] args) {
         ATM a = new ATM();
         a.StartAtm();
    }
}
class  ATM{
    Scanner sc = new Scanner(System.in);
      static int pin = 1234;
     float Amount ;
     int attempts = 3;
     public void  StartAtm(){
            System.out.println("Enter the pin: ");
            while(attempts>0) {
                 int  EnteredPin = sc.nextInt();
                if (pin != EnteredPin) {
                    attempts--;
                    System.out.println("❌ Invalid pin: ");
                    System.out.println("⚠️ Attemps left️: "+attempts );
                    System.out.println("Try again");
                }
                else {
                    System.out.println("Pin verified successfully😍 ");
                    DisplayMenu();
                    return;
                }
            }

         System.out.println("Too Many Attemps! try later");
    }
    public  void  DisplayMenu() {
        System.out.println("1.Check Balance ");
        System.out.println("2.Deposit Money ");
        System.out.println("3.withDrawMoney ");
        System.out.println("4.Change Pin ");
        System.out.println("5.Transaction History");
        System.out.println("6.Exit");
        int choice = sc.nextInt();
        switch (choice) {
            case 1:
                checkBalance();
                break;
            case 2:
                DepositMoney();
                break;
            case 3:
                withdrawMoney();
                break;
            case 4:
                changePin();
                break;
            case 5:
                exit();
                break;
            default:
                System.out.println("Invalid choice 😒");
        }
    }
    public void checkBalance() {
        System.out.println("Balance Amount:  ₹"+Amount);
        DisplayMenu();
    }
    public void DepositMoney(){
        System.out.println("Enter the Deposit Money");
        float deposit = sc.nextFloat();
        Amount = deposit+Amount;
        System.out.println("Deposit Successfully😊");
        System.out.println("New balance:  ₹"+Amount);
        DisplayMenu();
    }
    public  void withdrawMoney(){
        System.out.println("Enter the withdrawMoney");
          float withDraw= sc.nextFloat();
          if(withDraw>Amount){
              System.out.println("Insufficient Balance😢 ");
          }
          else{
              Amount = Amount-withDraw;
              System.out.println(" Money withdrawn Successfully");
              System.out.println("New Balance:  ₹"+Amount);
              DisplayMenu();
          }
    }
    public void  changePin(){
        System.out.println("Enter the old Pin: ");
        int oldPin = sc.nextInt();
        if(oldPin==pin){
            System.out.println("Enter the new Pin: ");
            int newPin = sc.nextInt();
            if(newPin>=1000 && newPin <=9999 ){
                int attemps =5;
                confPin(newPin,attemps);
            }
            else{
                System.out.println("PIN must be exactly 4 digits.");
                DisplayMenu();
            }
        }
        else {
            System.out.println("Old pin is incorrect");
            DisplayMenu();
        }
        DisplayMenu();
    }
    public void exit(){
        System.out.println("Thank you for visiting the ATM 🙏");
        System.out.println("Have a nice day 😊");
        DisplayMenu();
    }
    public  void  confPin(int newPin,int attemp){
         while(attemp>0) {
             int confirmPin = sc.nextInt();
             if (confirmPin == newPin) {
                 System.out.println("Pin changed Successfully😁");
                  pin = newPin;
                  return;
             } else {
                 attemp--;
                 System.out.println("wrong Confirmation Pin. Attempts left :"+attemp);
             }
         }
        System.out.println("Too many wrong attempts 😢! please try again");
    }


}
