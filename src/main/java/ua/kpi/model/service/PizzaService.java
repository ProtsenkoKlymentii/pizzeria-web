package ua.kpi.model.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import ua.kpi.model.entity.Pizza;

public class PizzaService {
    private static final PizzaService INSTANCE = new PizzaService();
    private final List<Pizza> pizzas = new ArrayList<>();

    private PizzaService() {
        // Базові піци
        pizzas.add(new Pizza.Builder().setId(1).setName("Маргарита").setPrice(150.0).build());
        pizzas.add(new Pizza.Builder().setId(2).setName("Пепероні").setPrice(180.0).build());
        
        // 2 нові піци, які вимагалися за завданням
        pizzas.add(new Pizza.Builder().setId(3).setName("Гавайська").setPrice(195.0).build());
        pizzas.add(new Pizza.Builder().setId(4).setName("Чотири Сири").setPrice(220.0).build());
    }

    public static PizzaService getInstance() {
        return INSTANCE;
    }

    public List<Pizza> getAll() {
        return new ArrayList<>(pizzas);
    }

    // ЛОГІКА СОРТУВАННЯ: Повертає список піц, відсортованих за ціною від найдешевшої до найдорожчої
    public List<Pizza> getAllSortedByPrice() {
        return pizzas.stream()
                .sorted(Comparator.comparingDouble(Pizza::getPrice))
                .collect(Collectors.toList());
    }

    public Pizza getById(int id) {
        return pizzas.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }
}