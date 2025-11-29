package state;

import entities.Pizza;
import entities.PizzaShop;

public class SelectPizzaState implements PizzaState {

    @Override
    public void selectPizza(PizzaShop pizzaShop, Pizza pizzaType) {
        pizzaShop.setPizza(pizzaType);
        System.out.println("Pizza selected is : " + pizzaType.getDescription() + " with cost: " + pizzaType.getCost());
        pizzaShop.setState(new MakePaymentState());

    }

    @Override
    public void makePayment(PizzaShop pizzaShop, int amount) {
        System.out.println("Please select pizza first before making payment.");
    }

    @Override
    public void cancelOrder(PizzaShop pizzaShop) {
        System.out.println("Please select pizza first before cancelling order.");
    }

}
