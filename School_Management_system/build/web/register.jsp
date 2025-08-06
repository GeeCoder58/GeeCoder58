<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Register - Girls Coding Academy</title>
</head>
<body>
    <h2>Register</h2>
    
    <form method="post" action="${pageContext.request.contextPath}/register">
        First Name: <input type="text" name="firstName" required /><br/>
        Last Name: <input type="text" name="lastName" required /><br/>
        Email: <input type="email" name="email" required /><br/>
        Password: <input type="password" name="password" required /><br/>
        Gender:
        <select name="gender" required>
            <option value="Male">Male</option>
            <option value="Female">Female</option>
            <option value="Other">Other</option>
        </select><br/>
        ID Number: <input type="text" name="IDNumber" required /><br/>
        Phone 1: <input type="text" name="phone1" /><br/>
        Phone 2: <input type="text" name="phone2" /><br/>

        Role:
        <select name="userRole" required>
            <option value="Student">Student</option>
            <option value="Teacher">Teacher</option>
            <option value="Parent">Parent</option>
            <option value="Admin">Admin</option>
        </select><br/>

        <h3>Address Details</h3>
        Street Name: <input type="text" name="streetName" required /><br/>
        Postal Code: <input type="text" name="postalCode" required /><br/>
        District: <input type="text" name="district" required /><br/>
        Country: <input type="text" name="country" required /><br/>

        <button type="submit">Register</button>
    </form>

    <% if (request.getParameter("error") != null) { %>
        <p style="color:red;">Registration failed. Try again.</p>
    <% } %>
</body>
</html>
