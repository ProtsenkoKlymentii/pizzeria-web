<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Піцерія - Список замовлень</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5">
    
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2>Керування замовленнями піцерії</h2>
        <a href="${pageContext.request.contextPath}/orders/add" class="btn btn-primary">+ Створити замовлення</a>
    </div>

    <c:if test="${not empty errorMessage}">
        <div class="alert alert-danger" role="alert">
            Помилка системи: ${errorMessage}
        </div>
    </c:if>

    <div class="card shadow-sm">
        <div class="card-body">
            <table class="table table-hover align-middle">
                <thead class="table-dark">
                <tr>
                    <th>ID</th>
                    <th>Адреса доставки</th>
                    <th>Клієнт (Допоміжна сутність)</th>
                    <th>Обрані піци</th>
                    <th>Загальна сума</th>
                    <th class="text-end">Дії</th>
                </tr>
                </thead>
                <tbody>
                <c:choose>
                    <c:when test="${not empty orders}">
                        <c:forEach var="order" items="${orders}">
                            <tr>
                                <td>${order.id}</td>
                                <td>${order.address}</td>
                                <td>
                                    <span class="badge bg-info text-dark">${order.customer.name}</span>
                                    <small class="text-muted">(ID: ${order.customer.id})</small>
                                </td>
                                <td>
                                    <c:forEach var="p" items="${order.pizzas}" varStatus="status">
                                        <span class="badge bg-success">${p.name}</span>${!status.last ? ', ' : ''}
                                    </c:forEach>
                                </td>
                                <td><strong>${order.totalPrice} грн</strong></td>
                                <td class="text-end">
                                    <a href="${pageContext.request.contextPath}/orders/edit?id=${order.id}" class="btn btn-sm btn-warning me-2">Редагувати</a>
                                    
                                    <form action="${pageContext.request.contextPath}/orders/delete" method="POST" class="d-inline" onsubmit="return confirm('Ви впевнені, що хочете видалити це замовлення?');">
                                        <input type="hidden" name="id" value="${order.id}">
                                        <button type="submit" class="btn btn-sm btn-danger">Видалити</button>
                                    </form>
                                </td>
                            </tr>
                        </c:forEach>
                    </c:when>
                    <c:otherwise>
                        <tr>
                            <td colspan="6" class="text-center text-muted py-4">Замовлень поки немає. Створіть перше!</td>
                        </tr>
                    </c:otherwise>
                </c:choose>
                </tbody>
            </table>
        </div>
    </div>
</div>
</body>
</html>