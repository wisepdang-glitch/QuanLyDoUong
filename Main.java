package ky2.bai33;

public class Main {
    public static void main(String[] args) {
        Customer customer = new Customer("phương");

        Drink drink1 = new Drink("matcha", "M", 30000);
        Drink drink2 = new Drink("kem chesse", "L", 35000);

        DrinkOrder order = new DrinkOrder(customer);

        order.addDrink(drink1, 2);
        order.addDrink(drink2, 3);

        order.printOrder();
        System.out.println("Total Price: " + order.calculateTotal());
    }
}

