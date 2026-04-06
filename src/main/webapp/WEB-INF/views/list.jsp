<%@ page isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<c:choose>

    <%-- If list is empty --%>
    <c:when test="${empty students}">
        <h3>No Students Found</h3>
    </c:when>

    <%-- If data exists --%>
    <c:otherwise>

        <table>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Address</th>
                <th>Subjects</th>
                <th>Actions</th>
            </tr>

            <c:forEach var="s" items="${students}">
                <tr>
                    <td>${s.id}</td>
                    <td>${s.name}</td>
                    <td>${s.address}</td>

                    <td>
                        <c:forEach var="sub" items="${s.subjects}">
                            ${sub}<br/>
                        </c:forEach>
                    </td>

                    <td>
                        <a class="edit" href="edit/${s.id}">Edit</a>
                        <a class="delete" href="delete/${s.id}"
                           onclick="return confirm('Are you sure you want to delete this student?')">
                           Delete
                        </a>
                    </td>
                </tr>
            </c:forEach>

        </table>

    </c:otherwise>

</c:choose>