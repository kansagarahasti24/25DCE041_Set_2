package kitchen.app;
import kitchen.model.*;

public class Main{

    public static void main(String[] args) throws Exception{

        DaySales sales = new DaySales();

        String[] a={"Pizza", "Soup", "Sushi", "Pasta"};
        String[] b={"Soup", "Pasta", "Burger", "Pizza"};

        Counter[] c={
            new DineInCounter(a, sales),
            new OnlineCounter(b, sales)
        };

        Thread t1 = new Thread(c[0]);
        Thread t2 = new Thread(c[1]);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        int rejected = 0;

        System.out.println("Day summary:");

        for(Counter x : c) {
            System.out.println(x.getName() + ": "+
                x.getBills()+" bill, "+
                x.getRejected()+" rejected, Rs. "+
                x.getAmount());

            rejected+=x.getRejected();
        }

        System.out.println("Total bills: "+sales.getBillCount());
        System.out.println("Rejected: "+rejected);
        System.out.println("Day total: Rs. "+sales.getTotal());
    }
}