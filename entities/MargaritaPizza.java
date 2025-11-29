package entities;

public class MargaritaPizza implements Pizza{

    private int cost;
    private String description;

    public MargaritaPizza() {
        this.cost = 500;
        this.description = "Margarita Pizza(only cheese)";
    }

    @Override
    public int getCost() {
        return cost;
    }

    @Override
    public String getDescription() {
        return description;
    }

    public void setCost(int cost) {
        this.cost = cost;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
