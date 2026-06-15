package ua.kpi.controller.command;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import ua.kpi.controller.FrontController;
import ua.kpi.controller.validator.Errors;
import ua.kpi.controller.validator.OrderValidator;
import ua.kpi.controller.validator.Validator;
import ua.kpi.model.entity.Customer;
import ua.kpi.model.entity.Order;
import ua.kpi.model.entity.Pizza;
import ua.kpi.model.service.CustomerService;
import ua.kpi.model.service.OrderService;
import ua.kpi.model.service.PizzaService;
import ua.kpi.utils.AttributesHolder;
import ua.kpi.utils.PagesHolder;

public class EditOrder implements Command {
    private final CustomerService customerService = CustomerService.getInstance();
    private final OrderService orderService = OrderService.getInstance();
    private final PizzaService pizzaService = PizzaService.getInstance();
    private final Validator<Order> orderValidator = new OrderValidator();

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Order order = buildOrder(request);
        Errors errors = new Errors();
        
        if (orderValidator.validate(order, errors)) {
            orderService.update(order);
            return FrontController.REDIRECT;
        }

        request.removeAttribute(AttributesHolder.ERROR_MESSAGE);
        request.setAttribute(AttributesHolder.ERRORS, errors);
        request.setAttribute("newMode", false);

        List<Customer> customerList = customerService.getAll();
        List<Pizza> sortedPizzas = pizzaService.getAllSortedByPrice();
        
        request.setAttribute(AttributesHolder.CUSTOMERS, customerList);
        request.setAttribute("pizzas", sortedPizzas);
        request.setAttribute(AttributesHolder.ORDER, order);
        return PagesHolder.ORDER;
    }

    private Order buildOrder(HttpServletRequest request) {
        String idParam = request.getParameter(AttributesHolder.ID);
        int id = (idParam != null && !idParam.trim().isEmpty()) ? Integer.parseInt(idParam.trim()) : 0;

        return new Order.Builder()
                .setId(id)
                .setAddress(request.getParameter(AttributesHolder.ADDRESS))
                .setCustomer(getCustomerFromRequest(request))
                .setPizzas(getPizzasFromRequest(request))
                .build();
    }

    private Customer getCustomerFromRequest(HttpServletRequest request) {
        try {
            int customerId = Integer.parseInt(request.getParameter(AttributesHolder.CUSTOMER_ID));
            return new Customer.Builder().setId(customerId).build();
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private List<Pizza> getPizzasFromRequest(HttpServletRequest request) {
        List<Pizza> pizzaList = new ArrayList<>();
        String[] pizzaIds = request.getParameterValues("pizzaIds");
        if (pizzaIds != null) {
            for (String idStr : pizzaIds) {
                try {
                    int id = Integer.parseInt(idStr.trim());
                    Pizza p = pizzaService.getById(id);
                    if (p != null) {
                        pizzaList.add(p);
                    }
                } catch (NumberFormatException ignored) {}
            }
        }
        return pizzaList;
    }
}