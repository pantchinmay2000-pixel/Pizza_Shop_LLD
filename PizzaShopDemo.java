import java.util.Arrays;
import java.util.List;

import entities.PizzaShop;
import payment.Upi;

public class PizzaShopDemo {
    public static void main(String[] args) {
        PizzaShop pizzaShop = PizzaShop.getInstance();
        pizzaShop.setPaymentStrategy(new Upi("12345678"));
        // Selecting a Margarita Pizza with Extra Cheese and Veggies
        List<String>toppings = Arrays.asList("Cheese", "Veggies");
        pizzaShop.selectPizza("Farmhouse", toppings);
        // Making payment using UPI
        pizzaShop.makePayment(830);
        // Canceling the order
        //pizzaShop.cancelOrder();
    }
}
