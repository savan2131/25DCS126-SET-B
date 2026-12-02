package kitchen.app;

import kitchen.model.*;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        DaySales sales = new DaySales();

        String[] d = {"Pizza", "Soup", "Sushi", "Pasta"};
        String[] o = {"Soup", "Pasta", "Burger", "Pizza"};

        Counter[] c = {
            new DineInCounter(d, sales),
            new OnlineCounter(o, sales)
        };

        Thread t1 = new Thread(c[0], c[0].getName());
        Thread t2 = new Thread(c[1], c[1].getName());

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("---- Day summary ----");

        System.out.println(
            c[0].getName() + ": " +
            c[0].getBills() + " bill(s), " +
            c[0].getRejected() + " rejected, Rs. " +
            c[0].getAmount()
        );

        System.out.println(
            c[1].getName() + ": " +
            c[1].getBills() + " bill(s), " +
            c[1].getRejected() + " rejected, Rs. " +
            c[1].getAmount()
        );

        System.out.println("Total bills: " + sales.getBillCount());

        System.out.println(
            "Rejected: " +
            (c[0].getRejected() + c[1].getRejected())
        );

        System.out.println("Day total: Rs. " + sales.getTotal());
    }
}
