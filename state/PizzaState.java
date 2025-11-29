package state;

import entities.Pizza;
import entities.PizzaShop;

public interface PizzaState {
    public void selectPizza(PizzaShop pizzaShop, Pizza pizzaType);
    public void makePayment(PizzaShop pizzaShop, int amount);
    public void cancelOrder(PizzaShop pizzaShop);
    
}
