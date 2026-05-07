import java.math.BigDecimal;

public class Supply {
    private String name;
    private int quantity;
    private double cost;

    boolean isConsumable;


    public Supply(String name, int quantity, double cost, boolean isConsumable) {
        if (quantity < 0) {throw new IllegalArgumentException("Quantity must be greater than 0");}
        if(cost < 0){throw new IllegalArgumentException("Cost must be greater than 0");}

        this.name = name;
        this.quantity = quantity;
        this.cost = cost;
        this.isConsumable = isConsumable;
    }

    public void setCost(double cost) {
        if(cost < 0){ throw new IllegalArgumentException("Cost must be greater than 0");}
        this.cost = cost;
    }

    public void setQuantity(int quantity) {
        if(quantity < 0){ throw new IllegalArgumentException("Quantity must be greater than 0");}
        this.quantity = quantity;
    }

    public  double getTotalPrice(){
        return cost * quantity;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean getCost() {
        return cost;
    }

    boolean isConsumable() {
        return isConsumable;
    }







    @Override
    public String toString(){
        return name + " || Quantity: " + quantity + "|| Cost : $" + cost;
    }
}
