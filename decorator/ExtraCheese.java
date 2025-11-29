package decorator;

import entities.Pizza;

public class ExtraCheese extends PizzaDecorator{

    int cost = 10;

    public ExtraCheese(Pizza pizza){
        super(pizza);
    }

    @Override
    public int getCost(){
       return decoratedPizza.getCost() + cost;
    }

    @Override
    public String getDescription(){
        return decoratedPizza.getDescription() + ", extra cheese";
    }
    
}
