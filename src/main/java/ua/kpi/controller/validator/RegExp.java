package ua.kpi.controller.validator;

public class RegExp {
    public static final String ADDRESS = "^[\\p{L}0-9\\s\\.,\\-]+$"; // Букви, цифри, роздільники
    public static final String NUMBER = "/\\d+"; // Для вирізання ID з URL
}