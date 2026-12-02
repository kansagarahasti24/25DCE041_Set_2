package kitchen.model;

public class DineInCounter extends Counter{

    public DineInCounter(String[] items, DaySales sales){
        super("Dine-in", items, sales);
    }

    int extraCharge(){
        return 20;
    }
}