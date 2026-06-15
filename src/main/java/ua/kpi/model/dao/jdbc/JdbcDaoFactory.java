package ua.kpi.model.dao.jdbc;

import java.sql.Connection;
import java.sql.SQLException;

import javax.naming.InitialContext;
import javax.sql.DataSource;

import ua.kpi.model.dao.CustomerDao;
import ua.kpi.model.dao.DaoConnection;
import ua.kpi.model.dao.DaoFactory;
import ua.kpi.model.dao.OrderDao;
import ua.kpi.model.dao.exception.DaoException;

public class JdbcDaoFactory extends DaoFactory {
    private final DataSource dataSource;

    public JdbcDaoFactory() {
        try {
            InitialContext ic = new InitialContext();
            // Назва пулу підключень, яку ми пропишемо в налаштуваннях Tomcat
            dataSource = (DataSource) ic.lookup("java:comp/env/jdbc/pizzeria_db");
        } catch(Exception e) {
            throw new DaoException(e);
        }
    }

    @Override
    public DaoConnection getConnection() {
        try {
            return new JdbcDaoConnection(dataSource.getConnection());
        } catch (SQLException e) {
            throw new DaoException(e);
        }
    }

    @Override
    public CustomerDao createCustomerDao(DaoConnection daoConnection) {
        JdbcDaoConnection jdbcConnection = (JdbcDaoConnection) daoConnection;
        Connection sqlConnection = jdbcConnection.getConnection();
        return new JdbcCustomerDao(sqlConnection);
    }

    @Override
    public OrderDao createOrderDao(DaoConnection daoConnection) {
        JdbcDaoConnection jdbcConnection = (JdbcDaoConnection) daoConnection;
        Connection sqlConnection = jdbcConnection.getConnection();
        return new JdbcOrderDao(sqlConnection);
    }
}