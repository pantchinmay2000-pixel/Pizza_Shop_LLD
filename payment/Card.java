package payment;

public class Card implements PaymentStrategy {
    String cardNumber;
    String cardHolderName;
    String cvv;
    String expiryDate;

    public Card(String cardNumber, String cardHolderName, String cvv, String expiryDate){
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
        this.cvv = cvv;
        this.expiryDate = expiryDate;
    }

    @Override
    public void makePayment(int amount){
        System.out.println("Paid "+amount+" using Card: "+cardNumber);
    }
    
}
