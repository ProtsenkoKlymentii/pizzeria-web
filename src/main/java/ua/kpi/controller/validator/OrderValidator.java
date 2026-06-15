package ua.kpi.controller.validator;

import java.util.regex.Pattern;

import ua.kpi.model.entity.Order;
import ua.kpi.utils.AttributesHolder;
import ua.kpi.utils.ErrorsMessages;

public class OrderValidator implements Validator<Order> {
    private final Pattern addressPattern = Pattern.compile(RegExp.ADDRESS);

    @Override
    public boolean validate(Order order, Errors errors) {
        if (order != null) {
            if (order.getAddress() == null || !addressPattern.matcher(order.getAddress()).matches()) {
                reject(errors, AttributesHolder.ADDRESS, ErrorsMessages.ADDRESS_INVALID);
            }
            if (order.getCustomer() == null || order.getCustomer().getId() == null) {
                reject(errors, AttributesHolder.CUSTOMER_ID, ErrorsMessages.CUSTOMER_INVALID);
            }
        } else {
            reject(errors, AttributesHolder.ORDER, ErrorsMessages.INVALID);
        }
        return !errors.hasError();
    }

    @Override
    public boolean validate(Order order) {
        return order != null 
            && order.getAddress() != null 
            && addressPattern.matcher(order.getAddress()).matches() 
            && order.getCustomer() != null 
            && order.getCustomer().getId() != null;
    }

    private void reject(Errors errors, String attribute, String message) {
        errors.addMessage(attribute, message);
        errors.setResult(false);
    }
}