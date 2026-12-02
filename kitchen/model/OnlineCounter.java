package kitchen.model;

public class OnlineCounter extends Counter{

    public OnlineCounter(String[] items, DaySales sales){
        super("Online", items, sales);
    }

    int extraCharge(){
        return 40;
    }
}