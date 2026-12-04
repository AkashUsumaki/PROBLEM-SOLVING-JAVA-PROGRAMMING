
public class FundTransfer1 {

    int totalBalance;
    String upiId;

    public FundTransfer1() {
        totalBalance = 0;
        upiId = "Not Assigned";
    }

    public FundTransfer1(int totalBalance) {
        this.totalBalance = totalBalance;
        upiId = "Not Assigned";
    }

    public FundTransfer1(int totalBalance, String upiId) {
        this.totalBalance = totalBalance;
        this.upiId = upiId;
    }

    void display() {
        System.out.println("UPI ID: " + upiId);
        System.out.println("Total Balance: " + totalBalance);
        System.out.println("--------------------");
    }

    public static void main(String[] args) {

        FundTransfer1 obj1 = new FundTransfer1();

        FundTransfer1 obj2 = new FundTransfer1(50000);

        FundTransfer1 obj3 = new FundTransfer1(100000, "akash@upi");

        obj1.display();
        obj2.display();
        obj3.display();
    }
}
