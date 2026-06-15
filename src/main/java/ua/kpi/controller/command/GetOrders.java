package ua.kpi.controller.command;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import ua.kpi.model.entity.Order;
import ua.kpi.model.service.OrderService;
import ua.kpi.utils.AttributesHolder;
import ua.kpi.utils.PagesHolder;

public class GetOrders implements Command {
    private final OrderService orderService = OrderService.getInstance();

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) {
        List<Order> orders = orderService.getAll();
        request.setAttribute(AttributesHolder.ORDERS, orders);
        return PagesHolder.ORDERS;
    }
}