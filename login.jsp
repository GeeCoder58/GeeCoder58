<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login - Girls Coding Academy</title>
    <link rel="stylesheet" type="text/css" href="../css/style.css">
</head>
<body>
    <div class="login-container">
        <h2>Girls Coding Login</h2>

        <!-- Display error if login fails -->
        <c:if test="${not empty error}">
            <div style="color:red;">${error}</div>
        </c:if>

        <form action="${pageContext.request.contextPath}/login" method="post">
            <div>
                <label>Email:</label><br>
                <input type="email" name="email" required>
            </div>
            <br>
            <div>
                <label>Password:</label><br>
                <input type="password" name="password" required>
            </div>
            <br>
            <div>
                <button type="submit">Login</button>
            </div>
        </form>

        <p>Don't have an account? <a href="register.jsp">Register here</a></p>
    </div>
</body>
</html>
