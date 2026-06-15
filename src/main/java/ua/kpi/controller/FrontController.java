package ua.kpi.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;

import ua.kpi.controller.command.Command;

public class FrontController extends HttpServlet {
    private static final Logger logger = Logger.getLogger(FrontController.class);
    
    public static final String REDIRECT = "redirect";
    private final CommandHolder commandHolder = new CommandHolder();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        processRequest(request, response);
    }

    private void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        if (request.getRequestURI().endsWith(".jsp") || request.getAttribute("javax.servlet.forward.request_uri") != null) {
            return;
        }

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        
        String path = request.getRequestURI().substring(request.getContextPath().length());
        String commandKey = request.getMethod().toUpperCase() + CommandHolder.DELIMITER + path;
        
        Command command = commandHolder.getCommand(commandKey);
        executeCommand(request, response, command);
    }

    private void executeCommand(HttpServletRequest request, HttpServletResponse response, Command command) 
            throws IOException, ServletException {
        
        String path;
        try {
            path = command.execute(request, response);
        } catch (Exception e) {
            // Замість throw new ServletException робимо безпечний відкат
            System.out.println("Системна помилка під час виконання команди:");
            e.printStackTrace();
            
            if (!response.isCommitted()) {
                // Передаємо загальне або делікатне повідомлення про помилку користувачу
                request.setAttribute("errorMessage", "Помилка в опрацюванні запиту: " + e.getMessage());
                // Форвардимо назад на список замовлень, де зверху з'явиться alert-блок
                request.getRequestDispatcher("/WEB-INF/jsp/orders.jsp").forward(request, response);
            }
            return;
        }

        if (path == null) return;

        if (path.trim().equalsIgnoreCase(REDIRECT)) {
            response.sendRedirect(request.getContextPath() + "/orders");
            return;
        }

        try {
            if (!response.isCommitted()) {
                request.getRequestDispatcher(path).forward(request, response);
            }
        } catch (Exception e) {
            System.out.println("Системна помилка під час рендеру сторінки:");
            e.printStackTrace();
            
            if (!response.isCommitted()) {
                request.setAttribute("errorMessage", "Помилка відображення сторінки.");
                request.getRequestDispatcher("/WEB-INF/jsp/orders.jsp").forward(request, response);
            }
        }
    }
}