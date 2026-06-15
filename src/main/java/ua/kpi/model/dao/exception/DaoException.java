package ua.kpi.model.dao.exception;

public class DaoException extends RuntimeException {
    
    public DaoException() {
        super();
    }

    public DaoException(String message) {
        super(message);
    }

    public DaoException(Exception cause) {
        super(cause);
    }

    public DaoException(String message, Exception cause) {
        super(message, cause);
    }
}