<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List, beans.employees" %>
<%
    List<employees> empleados = (List<employees>) request.getAttribute("empleados");
%>

<html>
<head><title>Lista de empleados</title></head>
<body>
<h1>Lista de empleados</h1>

<a href="${pageContext.request.contextPath}/WEB-INF/EmployeeForm">Crear nuevo empleado</a>
<br><br>

<table border="1" cellpadding="5">
    <tr>
        <th>ID</th>
        <th>Nombre</th>
        <th>Email</th>
        <th>Cargo</th>
        <th>Sueldo</th>
        <th>Acciones</th>
    </tr>

    <%
        if (empleados != null && !empleados.isEmpty()) {
            for (employees e : empleados) {
    %>
    <tr>
        <td><%= e.getEmployeeId() %></td>
        <td><%= e.getFullNameEmployee() %></td>
        <td><%= e.getEmail() %></td>
        <td><%= e.getJobId() %></td>
        <td><%= e.getSalary() %></td>
        <td>
            <a href="<%= request.getContextPath() %>/employee/form?id=<%= e.getEmployeeId() %>">✏ Editar</a> |
            <a href="<%= request.getContextPath() %>/employee/delete?id=<%= e.getEmployeeId() %>">🗑 Borrar</a>
        </td>
    </tr>
    <%
        }
    } else {
    %>
    <tr>
        <td colspan="6">No hay empleados registrados.</td>
    </tr>
    <%
        }
    %>
</table>
</body>
</html>
