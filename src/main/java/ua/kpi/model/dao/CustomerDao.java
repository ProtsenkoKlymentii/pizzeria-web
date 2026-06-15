package ua.kpi.model.dao;

import java.util.List;

import ua.kpi.model.entity.Customer;

public interface CustomerDao extends GenericDao<Customer> {
    List<Customer> findByName(String name);
}
