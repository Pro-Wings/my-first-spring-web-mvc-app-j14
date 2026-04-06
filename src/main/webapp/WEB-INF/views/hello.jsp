<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<body>
<h2><%= "Hello Java Developers.. Welcome to Spring Web MVC!!!" %></h2>

<h3>Enrolled for Course: ${course}</h3>
<h3>Current Time : ${time}</h3>

<h3>Student Id : ${student.id}</h3>
<h3>Student Name : ${student.name}</h3>
<h3>Student Address : ${student.address}</h3>

<h3>Student Subjects :</h3>
<c:forEach var="sub" items="${student.subjects}">
    <p>${sub}</p>
</c:forEach>

</body>
</html>