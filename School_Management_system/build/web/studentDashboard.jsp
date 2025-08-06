<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Student Dashboard - Girls Coding Academy</title>
</head>
<body>
    <h2>Welcome to Your Dashboard</h2>

    <h2>Enroll in Courses</h2>
    <ul>
        <c:forEach var="course" items="${courses}">
            <li>${course.name} - ${course.description}
                <form method="post" action="enroll">
                    <input type="hidden" name="courseId" value="${course.id}" />
                    <button type="submit">Enroll</button>
                </form>
            </li>
        </c:forEach>
    </ul>

    <h2> Attend Classes</h2>
    <p><a href="attendance">View Attendance Record</a></p>

    <h2> Complete Tasks</h2>
    <p><a href="tasks">View Assignments & Quizzes</a></p>

    <h2> Track Progress</h2>
    <p><a href="grades">View Grades & Reports</a></p>

    <h3> Pay Fees</h3>
    <p><a href="payments">View & Make Payments</a></p>

    <h3> Stay Connected</h3>
    <p><a href="notifications">View Notifications</a></p>
</body>
</html>
