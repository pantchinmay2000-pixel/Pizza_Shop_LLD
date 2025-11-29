package decorator;

import entities.Pizza;

public class PizzaDecorator implements Pizza{
    Pizza decoratedPizza;
    PizzaDecorator(Pizza pizza){
        this.decoratedPizza = pizza;
    }

    @Override
    public int getCost(){
        return decoratedPizza.getCost();
    }
    @Override
    public String getDescription(){
        return decoratedPizza.getDescription();
    }
}
