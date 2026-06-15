package ua.kpi.controller.command;

import java.io.IOException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import ua.kpi.controller.FrontController;
import ua.kpi.model.service.OrderService;
import ua.kpi.utils.AttributesHolder;

public class DeleteOrder implements Command {
    private final OrderService orderService = OrderService.getInstance();

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String idParam = request.getParameter(AttributesHolder.ID);
        
        if (idParam != null && !idParam.trim().isEmpty()) {
            try {
                int orderId = Integer.parseInt(idParam.trim());
                orderService.delete(orderId);
            } catch (NumberFormatException e) {
                // Ігноруємо або логуємо некоректний формат ID
            }
        }

        return FrontController.REDIRECT;
    }
}