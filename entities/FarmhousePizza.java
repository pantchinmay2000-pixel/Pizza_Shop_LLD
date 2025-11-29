package entities;

public class FarmhousePizza implements Pizza{
    private int cost;
    private String description;

    public FarmhousePizza() {
        this.cost = 800;
        this.description = "Farmhouse Pizza(cheese, capsicum, tomato, onion)";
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
