package ua.kpi.model.dao.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import ua.kpi.model.dao.OrderDao;
import ua.kpi.model.dao.exception.DaoException;
import ua.kpi.model.entity.Customer;
import ua.kpi.model.entity.Order;
import ua.kpi.model.entity.Pizza;

public class JdbcOrderDao extends AbstractJdbcDao<Order> implements OrderDao {
    private static final String DELETE_ORDER_BY_ID = "DELETE FROM orders WHERE id = ?";
    private static final String INSERT_INTO_ORDER = "INSERT INTO orders (address, customer_id, pizza_ids) VALUES (?, ?, ?)";
    private static final String SELECT_FROM_ORDER = "SELECT * FROM orders ";
    private static final String WHERE_ID = "WHERE id = ?";
    private static final String WHERE_CUSTOMER_ID = "WHERE customer_id = ?";
    private static final String UPDATE_ORDER = "UPDATE orders SET address = ?, customer_id = ?, pizza_ids = ? ";

    private static final String ID = "id";
    private static final String ADDRESS = "address";
    private static final String CUSTOMER_ID = "customer_id";
    private static final String PIZZA_IDS = "pizza_ids";

    public JdbcOrderDao(Connection connection) {
        super(connection);
    }

    @Override
    protected String getSelectAllQuery() {
        return SELECT_FROM_ORDER;
    }

    @Override
    protected String getCreateQuery() {
        return INSERT_INTO_ORDER;
    }

    @Override
    protected String getUpdateQuery() {
        return UPDATE_ORDER + WHERE_ID;
    }

    @Override
    protected String getDeleteQuery() {
        return DELETE_ORDER_BY_ID;
    }

    @Override
    protected String getSelectByIdQuery() {
        return SELECT_FROM_ORDER + WHERE_ID;
    }

    @Override
    protected Order getEntityFromResultSet(ResultSet resultSet) throws SQLException {
        String pizzaIdsStr = resultSet.getString(PIZZA_IDS);
        List<Pizza> pizzaList = new ArrayList<>();
        
        if (pizzaIdsStr != null && !pizzaIdsStr.trim().isEmpty()) {
            for (String idStr : pizzaIdsStr.split(",")) {
                try {
                    pizzaList.add(new Pizza.Builder().setId(Integer.parseInt(idStr.trim())).build());
                } catch (NumberFormatException ignored) {}
            }
        }

        return new Order.Builder()
                .setId(resultSet.getInt(ID))
                .setAddress(resultSet.getString(ADDRESS))
                .setCustomer(new Customer.Builder().setId(resultSet.getInt(CUSTOMER_ID)).build())
                .setPizzas(pizzaList)
                .build();
    }

    @Override
    protected void setIdForEntity(Order entity, int id) {
        entity.setId(id);
    }

    @Override
    protected void prepareStatementForInsert(PreparedStatement query, Order entity) throws SQLException {
        query.setString(1, entity.getAddress());
        query.setInt(2, entity.getCustomer().getId());
        
        String pizzaIdsStr = entity.getPizzas().stream()
                .map(p -> String.valueOf(p.getId()))
                .collect(Collectors.joining(","));
        query.setString(3, pizzaIdsStr);
    }

    @Override
    protected void prepareStatementForUpdate(PreparedStatement query, Order entity) throws SQLException {
        query.setString(1, entity.getAddress());
        query.setInt(2, entity.getCustomer().getId());
        
        String pizzaIdsStr = entity.getPizzas().stream()
                .map(p -> String.valueOf(p.getId()))
                .collect(Collectors.joining(","));
        query.setString(3, pizzaIdsStr);
        query.setInt(4, entity.getId());
    }

    @Override
    public List<Order> findByCustomerId(Integer customerId) {
        List<Order> result = new ArrayList<>();
        try (PreparedStatement query = connection.prepareStatement(SELECT_FROM_ORDER + WHERE_CUSTOMER_ID)) {
            query.setInt(1, customerId);
            ResultSet resultSet = query.executeQuery();
            while (resultSet.next()) {
                result.add(getEntityFromResultSet(resultSet));
            }
        } catch (SQLException e) {
            throw new DaoException(e);
        }
        return result;
    }
}