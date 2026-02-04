package ky2.bai33;
    public class Drink {
        private String name;
        private String size;
        private double price;

    public Drink (String name, String size, double price) {
        this.name = name;
        this.size = size;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public String getSize() {
        return size;
    }

    public double getFinalPrice() {
        if (size.equalsIgnoreCase("L")) {
            return price + 10000;
        }
        return price;
    }
}