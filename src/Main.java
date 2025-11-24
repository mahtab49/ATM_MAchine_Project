import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        AtmOperationInterf at = new AtmOperationImplem();
        int atmNumber=12345;
        int atmPin=123;

        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome To ATM machine");

        System.out.println("Enter the Number:  ");
        int atmnumber = sc.nextInt();
        System.out.println("Enter PIn:   ");
        int atmpin = sc.nextInt();

        if((atmnumber==atmNumber) && (atmPin==atmpin)){
           while (true){
               System.out.println("1.View Available Balance\n2.Withdraw Amount\n3.Deposit Amount\n4.View Ministatement\n5.Exit from the App");
               System.out.println("Enter the choices: ");
               int ch = sc.nextInt();
               if(ch==1){
                 at.viewBalance();

               } else if (ch==2) {
                   System.out.println("Enter amount to withdraw: ");
                   double withdrawAmount = sc.nextDouble();
                   at.withdrawAmount(withdrawAmount);


               } else if (ch==3) {
                   System.out.println("Enter amount to deposit: ");
                   double depositAmount = sc.nextDouble();
                   at.depositAmount(depositAmount);

               } else if (ch==4) {
                   at.viewMiniStatement();
               } else if (ch==5) {
                   System.out.println("Collect your ATM card\nThanks for using the Atm machine");
                   System.exit(0);

               }
               else {
                   System.out.println("Incorrect Choices!!!PLease enter the correct NUmber");

               }
           }
        }
        else {
            System.out.println("Incorrect userNumber & Pin");
            System.exit(0);
        }

        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

    }
}