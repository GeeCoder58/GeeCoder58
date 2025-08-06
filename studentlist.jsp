<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Student List</title>
</head>
<body>
<h2>Student List</h2>

<a href="students?action=new">Add New Student</a>
<br/><br/>

<table border="1" cellpadding="5" cellspacing="0">
    <tr>
        <th>ID</th>
        <th>Course ID</th>
        <th>Attendance ID</th>
        <th>Announcement ID</th>
        <th>User ID</th>
        <th>Actions</th>
    </tr>
    <c:forEach var="student" items="${listStudent}">
        <tr>
            <td>${student.std_id}</td>
            <td>${student.course_id}</td>
            <td>${student.attend_id}</td>
            <td>${student.announce_id}</td>
            <td>${student.user_id}</td>
            <td>
                <a href="students?action=edit&id=${student.std_id}">Edit</a> |
                <a href="students?action=delete&id=${student.std_id}" onclick="return confirm('Are you sure?')">Delete</a>
            </td>
        </tr>
    </c:forEach>
</table>

</body>
</html>
