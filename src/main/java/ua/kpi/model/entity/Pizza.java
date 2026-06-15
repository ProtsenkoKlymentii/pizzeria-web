package ua.kpi.model.entity;

public class Pizza {
    private final int id;
    private final String name;
    private final double price;

    private Pizza(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.price = builder.price;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }

    public static class Builder {
        private int id;
        private String name;
        private double price;

        public Builder setId(int id) {
            this.id = id;
            return this;
        }

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public Builder setPrice(double price) {
            this.price = price;
            return this;
        }

        public Pizza build() {
            return new Pizza(this);
        }
    }
}