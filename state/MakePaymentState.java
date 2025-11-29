package state;

import entities.Pizza;
import entities.PizzaShop;
import payment.PaymentStrategy;

public class MakePaymentState implements PizzaState {

    int amount;
    @Override 
    public void selectPizza(PizzaShop pizzaShop, Pizza pizzaType) {
        System.out.println("Pizza already selected. Proceed to payment.");
    }

    @Override
    public void makePayment(PizzaShop pizzaShop, int amount){
        this.amount = amount;
        PaymentStrategy paymentMethod = pizzaShop.getPaymentStrategy();
        if(amount < pizzaShop.getPizza().getCost()){
            System.out.println("Insufficient amount paid. Order cancelled.");
            return;
        }
        
        paymentMethod.makePayment(amount);
        System.out.println("Paymnent successful, please collect your pizza in 30 minutes");
        pizzaShop.setPizza(null);
        pizzaShop.setState(new SelectPizzaState());
    }

    @Override
    public void cancelOrder(PizzaShop pizzaShop) {
        System.out.println("Order cancelled, refund amount : " + amount);
        pizzaShop.setPizza(null);
        pizzaShop.setState(new SelectPizzaState());
    }
    
}
