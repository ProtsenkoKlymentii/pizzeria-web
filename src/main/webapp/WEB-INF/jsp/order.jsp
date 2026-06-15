<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <c:choose>
        <c:when test="${not empty order && order.id != 0}">
            <c:set var="isEdit" value="true"/>
            <title>Піцерія - Редагування замовлення №${order.id}</title>
        </c:when>
        <c:otherwise>
            <c:set var="isEdit" value="false"/>
            <title>Піцерія - Створення замовлення</title>
        </c:otherwise>
    </c:choose>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-8">
            <div class="card shadow-sm">
                <div class="card-header bg-dark text-white">
                    <h4 class="mb-0">
                        <c:choose>
                            <c:when test="${isEdit}">Редагування замовлення №${order.id}</c:when>
                            <c:otherwise>Створення нового замовлення</c:otherwise>
                        </c:choose>
                    </h4>
                </div>
                <div class="card-body p-4">

                    <c:if test="${not empty errorMessage}">
                        <div class="alert alert-danger" role="alert">
                            Помилка системи: ${errorMessage}
                        </div>
                    </c:if>

                    <form action="${pageContext.request.contextPath}/orders/${isEdit ? 'edit' : 'add'}" method="POST">
                        
                        <c:if test="${isEdit}">
                            <input type="hidden" name="id" value="${order.id}">
                        </c:if>

                        <div class="mb-3">
                            <label for="address" class="form-label">Адреса доставки</label>
                            <input type="text" class="form-control" id="address" name="address" value="${order.address}" required placeholder="Введіть адресу доставки">
                        </div>

                        <div class="mb-3">
                            <label for="customerId" class="form-label">Клієнт (Допоміжна сутність)</label>
                            <select class="form-select" id="customerId" name="customerId" required>
                                <option value="" disabled ${empty order.customer || order.customer.id == 0 ? 'selected' : ''}>Оберіть клієнта...</option>
                                <c:forEach var="customer" items="${customers}">
                                    <option value="${customer.id}" ${order.customer.id == customer.id ? 'selected' : ''}>
                                        ${customer.name} (ID: ${customer.id})
                                    </option>
                                </c:forEach>
                            </select>
                        </div>

                        <div class="mb-3">
                            <label for="pizzaIds" class="form-label">Оберіть піци (можна обрати декілька)</label>
                            <select class="form-select" id="pizzaIds" name="pizzaIds" multiple size="5" required>
                                <c:forEach var="pizza" items="${pizzas}">
                                    <c:set var="isSelected" value="false"/>
                                    <c:forEach var="orderedPizza" items="${order.pizzas}">
                                        <c:if test="${orderedPizza.id == pizza.id}">
                                            <c:set var="isSelected" value="true"/>
                                        </c:if>
                                    </c:forEach>
                                    <option value="${pizza.id}" ${isSelected ? 'selected' : ''}>
                                        ${pizza.name} — ${pizza.price} грн
                                    </option>
                                </c:forEach>
                            </select>
                            <div class="form-text text-muted">Затисніть клавішу Ctrl (або Cmd), щоб обрати кілька позицій одночасно.</div>
                        </div>

                        <div class="d-flex justify-content-between align-items-center mt-4">
                            <a href="${pageContext.request.contextPath}/orders" class="btn btn-secondary">Скасувати</a>
                            <button type="submit" class="btn btn-primary">Зберегти замовлення</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>
</body>
</html>