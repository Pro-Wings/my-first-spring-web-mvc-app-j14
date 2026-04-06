<%@ page isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<body>

<h2>Student Details Submitted</h2>

Id: ${student.id} <br/>
Name: ${student.name} <br/>
Address: ${student.address} <br/>

Subjects:
<c:forEach var="sub" items="${student.subjects}">
    <p>${sub}</p>
</c:forEach>

			<a href="home">Home</a>

</body>
</html>