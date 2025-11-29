package entities;
import java.util.List;

import decorator.ExtraCheese;
import decorator.ExtraVeggies;
import payment.PaymentStrategy;
import state.PizzaState;
import state.SelectPizzaState;

public class PizzaShop {
    PizzaState state;
    Pizza pizza;
    PaymentStrategy paymentStrategy;
    private static PizzaShop pizzaShop;

    private PizzaShop(){
        this.state = null;
    }

    public static PizzaShop getInstance(){
        if(pizzaShop == null){
            synchronized(PizzaShop.class){
                if(pizzaShop == null){
                    pizzaShop = new PizzaShop();
                    pizzaShop.setState(new SelectPizzaState());
                }
            }
        }
        return pizzaShop;
    }

    public void selectPizza(String pizzaType, List<String>toppings){
        
        Pizza pizza;
        //should be implemented using Factory Design Pattern , but I am lazy.
        if(pizzaType.equalsIgnoreCase("Margarita")){
            pizza = new MargaritaPizza();
        } else if(pizzaType.equalsIgnoreCase("Farmhouse")){
            pizza = new FarmhousePizza();
        } else {
            System.out.println("Invalid Pizza Type");
            return;
        }

        //should be implemented using Factory Design Pattern , but I am laz
        for(String topping : toppings){
            if(topping.equalsIgnoreCase("Cheese")){
                pizza = new ExtraCheese(pizza);
            } else if(topping.equalsIgnoreCase("Veggies")){
                pizza = new ExtraVeggies(pizza);
            } else {
                System.out.println("Invalid Topping: " + topping);
                return;
            }      
        }
        PizzaShop.pizzaShop.getState().selectPizza(this, pizza);

    }

    public void makePayment(int amount){
        PizzaShop.pizzaShop.getState().makePayment(this, amount);
    }

    public void cancelOrder(){
        PizzaShop.pizzaShop.getState().cancelOrder(this);
    }

    public PizzaState getState() {
        return state;
    }

    public void setState(PizzaState state) {
        this.state = state;
    }

    public Pizza getPizza() {
        return pizza;
    }

    public void setPizza(Pizza pizza) {
        this.pizza = pizza;
    }

    public PaymentStrategy getPaymentStrategy() {
        return paymentStrategy;
    }

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

}
