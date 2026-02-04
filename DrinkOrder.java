package ky2.bai33;

import java.util.ArrayList;

public class DrinkOrder {
    private Customer customer;
    private ArrayList<Drink> drinks;
    private ArrayList<Integer> quantities;

    public DrinkOrder(Customer customer) {
        this.customer = customer;
        this.drinks = new ArrayList<>();
        this.quantities = new ArrayList<>();
    }

    public void addDrink(Drink drink, int quantity) {
        drinks.add(drink);
        quantities.add(quantity);
    }

    public double calculateTotal() {
        double total = 0;
        int totalCups = 0;

        for (int i = 0; i < drinks.size(); i++) {
            total += drinks.get(i).getFinalPrice() * quantities.get(i);
            totalCups += quantities.get(i);
        }

        if (totalCups >= 5) {
            total *= 0.9;
        }

        return total;
    }

    public void printOrder() {
        System.out.println("Khách hàng: " + customer.getName());

        for (int i = 0; i < drinks.size(); i++) {
            System.out.println(
                drinks.get(i).getName() +
                " | Size: " + drinks.get(i).getSize() +
                " | Số lượng: " + quantities.get(i)
            );
        }

        System.out.println("Tổng tiền: " + calculateTotal() + " đ");
    }
}
