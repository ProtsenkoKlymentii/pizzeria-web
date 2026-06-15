package ua.kpi.controller;

import java.util.HashMap;
import java.util.Map;

import ua.kpi.controller.command.AddOrder;
import ua.kpi.controller.command.Command;
import ua.kpi.controller.command.DeleteOrder;
import ua.kpi.controller.command.EditOrder;
import ua.kpi.controller.command.GetOrder;
import ua.kpi.controller.command.GetOrders;
import ua.kpi.utils.PagesHolder;
import ua.kpi.utils.PathsHolder;

public class CommandHolder {
    public static final String DELIMITER = ":";
    private static final String GET = "GET" + DELIMITER;
    private static final String POST = "POST" + DELIMITER;

    private final Map<String, Command> commands = new HashMap<>();

    public CommandHolder() {
        initCommands();
    }

    private void initCommands() {
        // Реєструємо команди для нашої Піцерії
        commands.put(GET + PathsHolder.ORDERS, new GetOrders());
        commands.put(GET + PathsHolder.ADD_ORDER, new GetOrder());
        commands.put(GET + PathsHolder.EDIT_ORDER, new GetOrder());

        commands.put(POST + PathsHolder.ADD_ORDER, new AddOrder());
        commands.put(POST + PathsHolder.EDIT_ORDER, new EditOrder());
        commands.put(POST + PathsHolder.DELETE_ORDER, new DeleteOrder());
    }

    Command getCommand(String commandKey) {
        return commands.getOrDefault(commandKey, (req, resp) -> PagesHolder.PAGE_NOT_FOUND);
    }
}