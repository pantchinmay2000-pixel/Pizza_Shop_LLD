package payment;

public class Upi implements PaymentStrategy {
    String upiId;
    public Upi(String upiId){
        this.upiId = upiId;
    }

    @Override
    public void makePayment(int amount){
        System.out.println("Paid "+amount+" using UPI ID: "+upiId);
    }
    
}
