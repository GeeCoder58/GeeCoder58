<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>${student == null ? "Add New Student" : "Edit Student"}</title>
</head>
<body>

<h2>${student == null ? "Add New Student" : "Edit Student"}</h2>

<form action="students?action=${student == null ? 'insert' : 'update'}" method="post">

    <c:if test="${student != null}">
        <input type="hidden" name="std_id" value="${student.std_id}"/>
    </c:if>

    <label>Course ID:</label>
    <input type="number" name="courseId" value="${student != null ? student.course_id : ''}" required/><br/><br/>

    <label>Attendance ID:</label>
    <input type="number" name="attendId" value="${student != null ? student.attend_id : ''}" required/><br/><br/>

    <label>Announcement ID:</label>
    <input type="number" name="announceId" value="${student != null ? student.announce_id : ''}" required/><br/><br/>

    <label>User ID:</label>
    <input type="number" name="userId" value="${student != null ? student.user_id : ''}" required/><br/><br/>

    <input type="submit" value="${student == null ? 'Add Student' : 'Update Student'}"/>
</form>

<br/>
<a href="students">Back to List</a>

</body>
</html>
