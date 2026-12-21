class BankAccount{
    int accNo;
    double balance;
    BankAccount(int accNo,double balance){
        this.accNo =accNo;
        this.balance = balance;
    }
    void withdrawl(){
    }
}

class SavingsAcc extends BankAccount{
    double amount;
    SavingsAcc(int accNo,double balance,double amount){
        super(accNo,balance);
        this.amount = amount;
    }
    void withdrawl(){
        System.out.println("==========================");
        System.out.println("Your AccNo: "+accNo);
        System.out.println("Your Balance is: "+balance);
        if(balance-amount >5000){
            System.out.println("Successfully Withdrawl amount: "+amount);
            System.out.println("Your Current Balance is: "+(balance-amount));
           
        }
        else{
            System.out.println("Cant Withdrawl!");
        }

    }
}
class CurrentAcc extends BankAccount{
    double amount;
    CurrentAcc(int accNo,double balance,double amount){
        super(accNo,balance);
        this.amount = amount;
    }
    void withdrawl(){
        System.out.println("==========================");
        System.out.println("Your AccNo: "+accNo);
        System.out.println("Your Balance is: "+balance);
      if(balance<amount){
        if(amount-balance>50000){
            System.out.println("Cant withdrawl!");
        }
        else{
            System.out.println("Withdrawl Successfully amount: "+ amount);
            System.out.println("Your AccBalance is: 0");
            System.out.println("Your Remaining Draft amount is: "+(50000-(amount-balance)));
        }
        
      }
      else{
        System.out.println("Successfully Withdrawl amount "+amount);
        System.out.println("Your Current Acc Balance is "+ (balance-amount));
      }

    }
}

class SeniorCitAcc extends BankAccount{
    double amount;
    SeniorCitAcc(int accNo,double balance,double amount){
        super(accNo,balance);
        this.amount = amount;
    }
    void withdrawl(){
        System.out.println("==========================");
        System.out.println("Your AccNo: "+accNo);
        System.out.println("Your Balance is: "+balance);
        if(balance<amount){
        if(amount-balance>2000){
            System.out.println("Cant withdrawl!");
        }
        else{
            System.out.println("Withdrawl Successfully amount: "+ amount);
            System.out.println("Your Current AccBalance is: 0");
            System.out.println("Your Remaining Draft amount is: "+(2000-(amount-balance)));
        }
        
      }
      else{
        System.out.println("Successfully Withdrawl amount "+amount);
        System.out.println("Your Acc Balance is "+ (balance-amount));
      }

    }
}
public class WithdrawlManagement {
    public static void main(String[] args){
        BankAccount sa = new SavingsAcc(100000,20000,10000);
         BankAccount ca = new CurrentAcc(100001,20000,40000);
         BankAccount ssa = new SeniorCitAcc(100002,20000,22000);
         sa.withdrawl();
         ca.withdrawl();
         ssa.withdrawl();
    }
    
}
