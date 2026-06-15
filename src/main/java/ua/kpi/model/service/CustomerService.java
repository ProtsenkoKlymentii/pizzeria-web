package ua.kpi.model.service;

import java.util.List;

import ua.kpi.model.dao.CustomerDao;
import ua.kpi.model.dao.DaoConnection;
import ua.kpi.model.dao.DaoFactory;
import ua.kpi.model.entity.Customer;

public class CustomerService {
    private static CustomerService instance;
    private final DaoFactory daoFactory = DaoFactory.getInstance();

    private CustomerService() {}

    public static synchronized CustomerService getInstance() {
        if (instance == null) {
            instance = new CustomerService();
        }
        return instance;
    }

    public List<Customer> getAll() {
        try (DaoConnection connection = daoFactory.getConnection()) {
            CustomerDao customerDao = daoFactory.createCustomerDao(connection);
            return customerDao.findAll();
        }
    }
}