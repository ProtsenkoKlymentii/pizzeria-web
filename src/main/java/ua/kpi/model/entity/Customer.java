package ua.kpi.model.entity;

import java.util.Objects;

public class Customer {
    private Integer id;
    private String name;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Customer customer = (Customer) o;
        return Objects.equals(id, customer.id) && Objects.equals(name, customer.name);
    }

    @Override
    public int hashCode() { return Objects.hash(id, name); }

    public static class Builder {
        private final Customer instance = new Customer();

        public Builder setId(int id) {
            instance.id = id;
            return this;
        }
        public Builder setName(String name) {
            instance.name = name;
            return this;
        }
        public Customer build() { return instance; }
    }
}