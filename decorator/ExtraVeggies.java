package decorator;

import entities.Pizza;

public class ExtraVeggies extends PizzaDecorator{
    int cost = 20;

    public ExtraVeggies(Pizza pizza){
        super(pizza);
    }

    @Override
    public int getCost(){
       return decoratedPizza.getCost() + cost;
    }

    @Override
    public String getDescription(){
        return decoratedPizza.getDescription() + ", extra veggies";
    }
    
}
