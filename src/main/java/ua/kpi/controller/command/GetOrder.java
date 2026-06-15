package ua.kpi.controller.command;

import java.util.List;
import java.util.Optional;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import ua.kpi.model.entity.Customer;
import ua.kpi.model.entity.Order;
import ua.kpi.model.entity.Pizza;
import ua.kpi.model.service.CustomerService;
import ua.kpi.model.service.OrderService;
import ua.kpi.model.service.PizzaService;
import ua.kpi.utils.AttributesHolder;
import ua.kpi.utils.PagesHolder;
import ua.kpi.utils.PathsHolder;

public class GetOrder implements Command {
    private final CustomerService customerService = CustomerService.getInstance();
    private final OrderService orderService = OrderService.getInstance();
    private final PizzaService pizzaService = PizzaService.getInstance(); // Додано сервіс піц

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) {
        // 1. Завантажуємо клієнтів для випадаючого списку (потрібно завжди)
        List<Customer> customerList = customerService.getAll();
        request.setAttribute(AttributesHolder.CUSTOMERS, customerList);

        // 2. Завантажуємо відсортовані піци для випадаючого списку (потрібно завжди)
        List<Pizza> sortedPizzas = pizzaService.getAllSortedByPrice();
        request.setAttribute("pizzas", sortedPizzas);

        String path = request.getRequestURI();

        // 3. Розділяємо логіку створення та редагування
        if (path.contains(PathsHolder.EDIT_ORDER)) {
            // Режим РЕДАГУВАННЯ
            request.setAttribute("newMode", false);

            // Безпечно дістаємо ID з параметра посилання (наприклад, ?id=6)
            String idParam = request.getParameter("id");
            if (idParam != null && !idParam.trim().isEmpty()) {
                try {
                    int orderId = Integer.parseInt(idParam.trim());
                    Optional<Order> order = orderService.getById(orderId);
                    order.ifPresent(o -> request.setAttribute(AttributesHolder.ORDER, o));
                } catch (NumberFormatException e) {
                    request.setAttribute(AttributesHolder.ERROR_MESSAGE, "Некоректний формат ID замовлення.");
                }
            }
        } else {
            // Режим СТВОРЕННЯ (якщо прийшли з PathsHolder.ADD_ORDER)
            request.setAttribute("newMode", true);
            // Виправлено: Створюємо порожній об'єкт через Builder, щоб уникнути помилки компіляції
            request.setAttribute(AttributesHolder.ORDER, new Order.Builder().build()); 
        }

        return PagesHolder.ORDER;
    }
}