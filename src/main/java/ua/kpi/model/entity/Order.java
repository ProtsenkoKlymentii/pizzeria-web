package ua.kpi.model.entity;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private int id;
    private final String address;
    private Customer customer;
    private List<Pizza> pizzas = new ArrayList<>();

    private Order(Builder builder) {
        this.id = builder.id;
        this.address = builder.address;
        this.customer = builder.customer;
        this.pizzas = builder.pizzas != null ? builder.pizzas : new ArrayList<>();
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void setPizzas(List<Pizza> pizzas) {
        this.pizzas = pizzas;
    }

    public int getId() {
        return id;
    }

    public String getAddress() {
        return address;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<Pizza> getPizzas() {
        return pizzas;
    }

    // Розрахунок суми всіх піц у замовленні
    public double getTotalPrice() {
        return pizzas.stream().mapToDouble(Pizza::getPrice).sum();
    }

    public static class Builder {
        private int id;
        private String address;
        private Customer customer;
        private List<Pizza> pizzas = new ArrayList<>();

        public Builder setId(int id) {
            this.id = id;
            return this;
        }

        public Builder setAddress(String address) {
            this.address = address;
            return this;
        }

        public Builder setCustomer(Customer customer) {
            this.customer = customer;
            return this;
        }

        public Builder setPizzas(List<Pizza> pizzas) {
            this.pizzas = pizzas;
            return this;
        }

        public Order build() {
            return new Order(this);
        }
    }
}