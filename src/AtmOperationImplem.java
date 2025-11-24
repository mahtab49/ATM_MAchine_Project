import java.util.HashMap;
import java.util.Map;

public class AtmOperationImplem implements AtmOperationInterf{


    ATM atm = new ATM();
    Map<Double,String>minis = new HashMap<>();
    @Override
    public void viewBalance() {
        System.out.println("AVailable balance is: "+ atm.getBalance());

    }

    @Override
    public void withdrawAmount(double withdrawAmount) {
        if(withdrawAmount<= atm.getBalance()){
            minis.put(withdrawAmount," AMount withdrawn...");
            System.out.println("Collect the cash: "+withdrawAmount);
            atm.setBalance(atm.getBalance()-withdrawAmount);
            viewBalance();
        }
        else {
            System.out.println("Insufficient AMount........");
        }



    }

    @Override
    public void depositAmount(double depositAmount) {
        minis.put(depositAmount," AMount depositted...");
        System.out.println(depositAmount+" depositted Successfully !!!");
        atm.setBalance(atm.getBalance()+depositAmount);
        viewBalance();



    }

    @Override
    public void viewMiniStatement() {
        for (Map.Entry<Double,String>m:minis.entrySet()){
            System.out.println(m.getKey()+m.getValue());
        }

    }
}
