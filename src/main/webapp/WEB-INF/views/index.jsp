<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<body>

<h2>Student Registration Form</h2>

<form action="registerStudent" method="post">

    Id: <input type="text" name="id"/><br/><br/>
    Name: <input type="text" name="name"/><br/><br/>
    Address: <input type="text" name="address"/><br/><br/>

    Subjects:
    <input type="checkbox" name="subjects" value="Maths"/> Maths
    <input type="checkbox" name="subjects" value="Physics"/> Physics
    <input type="checkbox" name="subjects" value="Chemistry"/> Chemistry
    <br/><br/>

    <input type="submit" value="Submit"/>

</form>

</body>
</html>