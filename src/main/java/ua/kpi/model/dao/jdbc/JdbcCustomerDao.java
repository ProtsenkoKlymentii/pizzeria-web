package ua.kpi.model.dao.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import ua.kpi.model.dao.CustomerDao;
import ua.kpi.model.entity.Customer;

public class JdbcCustomerDao extends AbstractJdbcDao<Customer> implements CustomerDao {
    private static final String DELETE_CUSTOMER_BY_ID = "DELETE FROM customer WHERE id = ?";
    private static final String INSERT_INTO_CUSTOMER = "INSERT INTO customer (name) VALUES (?)";
    private static final String SELECT_FROM_CUSTOMER = "SELECT * FROM customer ";
    private static final String ORDER_BY_ID = "ORDER BY customer.id ";
    private static final String WHERE_ID = "WHERE id = ?";

    private static final String ID = "id";
    private static final String NAME = "name";

    public JdbcCustomerDao(Connection connection) {
        super(connection);
    }

    @Override
    protected String getSelectAllQuery() {
        return SELECT_FROM_CUSTOMER + ORDER_BY_ID;
    }

    @Override
    protected String getCreateQuery() {
        return INSERT_INTO_CUSTOMER;
    }

    @Override
    protected String getUpdateQuery() {
        // За умовою лабораторної роботи, допоміжну сутність ми не редагуємо через веб
        throw new UnsupportedOperationException();
    }

    @Override
    protected String getDeleteQuery() {
        return DELETE_CUSTOMER_BY_ID;
    }

    @Override
    protected Customer getEntityFromResultSet(ResultSet resultSet) throws SQLException {
        return new Customer.Builder()
                .setId(resultSet.getInt(ID))
                .setName(resultSet.getString(NAME))
                .build();
    }

    @Override
    protected void setIdForEntity(Customer entity, int id) {
        entity.setId(id);
    }

    @Override
    protected void prepareStatementForInsert(PreparedStatement query, Customer entity) throws SQLException {
        query.setString(1, entity.getName());
    }

    @Override
    protected void prepareStatementForUpdate(PreparedStatement query, Customer entity) {
        throw new UnsupportedOperationException();
    }

    @Override
    protected String getSelectByIdQuery() {
        return SELECT_FROM_CUSTOMER + WHERE_ID;
    }

    @Override
    public List<Customer> findByName(String name) {
        throw new UnsupportedOperationException();
    }
}