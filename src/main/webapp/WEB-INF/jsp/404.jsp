<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Сторінку не знайдено</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="text-center bg-light" style="padding-top: 10%;">
    <h1 class="display-1 text-danger">404</h1>
    <h2>Упс! Сторінку не знайдено</h2>
    <p class="text-muted">Маршрут, який ви ввели, не зареєстрований у системі.</p>
    <a href="${pageContext.request.contextPath}/orders" class="btn btn-primary mt-3">Повернутися до замовлень</a>
</body>
</html>