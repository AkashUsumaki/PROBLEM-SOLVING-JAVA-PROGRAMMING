public class FundTransfer{
         int totalBalance;
         double amount;
         String UPI_ID;
         long AccNumer;
         String mobileNo;
         boolean isImmetiate;
         double Reminder;                                //EXAMPLE OF METHOD OVERLOADING
         

    public FundTransfer(int totalBalance,
         double amount,
         String UPI_ID,
         long AccNumer,
         String mobileNo,
         boolean isImmetiate, double Reminder){
            
         this.totalBalance = totalBalance;
         this.amount = amount;
         this.UPI_ID = UPI_ID;
         this.AccNumer = AccNumer;
         this.mobileNo = mobileNo;
         this.isImmetiate = isImmetiate;
         this.Reminder = Reminder;

    }
    void Transfer(long AccNumber, double amount){
        this.AccNumer = AccNumber;
        this.amount = amount;
        System.out.println("Amount of " + amount + " is transferred to account number " + AccNumber);
        totalBalance -= amount;
        System.out.println("The Current Balance is " +totalBalance);
    }
    void Transfer(String UPI_ID, double amount){
        this.UPI_ID = UPI_ID;
        this.amount = amount;
        if(amount <= 100000){
        totalBalance -= amount;
        System.out.println("Amount of "+ amount + " is transferred to this UPI ID" + UPI_ID);
        System.out.println("The Current Balance is " +totalBalance);
    }
}
    
    void Transfer(long AccNumber, double amount, boolean isImmediate){
        if(isImmediate == true){
            System.out.println("Amount of "+ amount + " is transferred to this IMPS Account Number " + AccNumber);
            int gst = (int) (amount * 0.18);
            totalBalance -= (amount + gst +5);
            System.out.println("The Current Balance is " +totalBalance);
        }
        else{
            Transfer(AccNumber,amount);
        }
    }
    void Transfer(String mobileNo, int amount){
        System.out.println("Amount of "+ amount + " is transferred to this Mobile Number " + mobileNo);
        totalBalance -= amount;
        System.out.println("The Current Balance is " +totalBalance);
    }

    public static void main(String[] args) {
        FundTransfer obj = new FundTransfer(100000, 0, "abc@upi", 1234567890L, "9876543210", true, 5000);
        obj.Transfer(234567890, 5000);
        obj.Transfer("xyz@upi", 10000);
        obj.Transfer(345678901, 2000, true);
        obj.Transfer("9876543210", 5000);
    }
}