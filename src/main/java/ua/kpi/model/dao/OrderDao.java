package ua.kpi.model.dao;

import ua.kpi.model.entity.Order;
import java.util.List;

public interface OrderDao extends GenericDao<Order> {
    List<Order> findByCustomerId(Integer customerId);
}