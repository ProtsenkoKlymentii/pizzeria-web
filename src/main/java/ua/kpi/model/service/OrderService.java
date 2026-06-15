package ua.kpi.model.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import ua.kpi.model.dao.CustomerDao;
import ua.kpi.model.dao.DaoConnection;
import ua.kpi.model.dao.DaoFactory;
import ua.kpi.model.dao.OrderDao;
import ua.kpi.model.entity.Order;
import ua.kpi.model.entity.Pizza;

public class OrderService {
    private static OrderService instance;
    private final DaoFactory daoFactory = DaoFactory.getInstance();
    private final PizzaService pizzaService = PizzaService.getInstance();

    private OrderService() {}

    public static synchronized OrderService getInstance() {
        if (instance == null) {
            instance = new OrderService();
        }
        return instance;
    }

    // CREATE - Створення нового замовлення
    public void create(Order order) {
        try (DaoConnection connection = daoFactory.getConnection()) {
            OrderDao orderDao = daoFactory.createOrderDao(connection);
            orderDao.create(order);
        }
    }

    // READ ALL - Отримання всіх замовлень з повними даними клієнтів та списком піц
    public List<Order> getAll() {
        try (DaoConnection connection = daoFactory.getConnection()) {
            OrderDao orderDao = daoFactory.createOrderDao(connection);
            CustomerDao customerDao = daoFactory.createCustomerDao(connection);
            
            List<Order> orders = orderDao.findAll();
            
            for (Order order : orders) {
                // Збагачення даними клієнта
                if (order.getCustomer() != null && order.getCustomer().getId() != null) {
                    customerDao.find(order.getCustomer().getId())
                            .ifPresent(order::setCustomer);
                }
                
                // Збагачення списком повних об'єктів піц
                if (order.getPizzas() != null) {
                    // Виправлено: замінено CompletePizza на Pizza
                    List<Pizza> completePizzas = new ArrayList<>();
                    for (Pizza lightPizza : order.getPizzas()) {
                        Pizza complete = pizzaService.getById(lightPizza.getId());
                        if (complete != null) {
                            completePizzas.add(complete);
                        }
                    }
                    order.setPizzas(completePizzas);
                }
            }
            return orders;
        }
    }

    // READ BY ID - Отримання замовлення за його ідентифікатором
    public Optional<Order> getById(int id) {
        try (DaoConnection connection = daoFactory.getConnection()) {
            OrderDao orderDao = daoFactory.createOrderDao(connection);
            CustomerDao customerDao = daoFactory.createCustomerDao(connection);
            
            Optional<Order> orderOpt = orderDao.find(id);
            if (orderOpt.isPresent()) {
                Order order = orderOpt.get();
                
                if (order.getCustomer() != null && order.getCustomer().getId() != null) {
                    customerDao.find(order.getCustomer().getId())
                            .ifPresent(order::setCustomer);
                }
                
                if (order.getPizzas() != null) {
                    List<Pizza> completePizzas = new ArrayList<>();
                    for (Pizza lightPizza : order.getPizzas()) {
                        Pizza complete = pizzaService.getById(lightPizza.getId());
                        if (complete != null) {
                            completePizzas.add(complete);
                        }
                    }
                    order.setPizzas(completePizzas);
                }
                return Optional.of(order);
            }
            return Optional.empty();
        }
    }

    // UPDATE - Оновлення даних замовлення
    public void update(Order order) {
        try (DaoConnection connection = daoFactory.getConnection()) {
            OrderDao orderDao = daoFactory.createOrderDao(connection);
            orderDao.update(order);
        }
    }

    // DELETE - Видалення замовлення
    public void delete(int id) {
        try (DaoConnection connection = daoFactory.getConnection()) {
            OrderDao orderDao = daoFactory.createOrderDao(connection);
            orderDao.delete(id);
        }
    }
}