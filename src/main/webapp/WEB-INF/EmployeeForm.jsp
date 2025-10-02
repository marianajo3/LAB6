<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="beans.employees" %>
<%employees emp = (employees) request.getAttribute("empleado");%>
<html>
<head>
    <title><%= emp != null ? "Editar Empleado" : "Nuevo Empleado" %></title>
</head>
<body>
<h1><%= emp != null ? "Editar Empleado" : "Nuevo Empleado" %></h1>
<form method="post" action="${pageContext.request.contextPath}/employee/save">
    <%
        if (emp != null) {
    %>
    <input type="hidden" name="id" value="<%= emp.getEmployeeId() %>">
    <%
        }
    %>
    Nombre: <input type="text" name="nombre" value="<%= emp != null ? emp.getFullNameEmployee() : "" %>" required><br>
    Email: <input type="email" name="email" value="<%= emp != null ? emp.getEmail() : "" %>" required><br>
    Job ID: <input type="text" name="jobId" value="<%= emp != null ? emp.getJobId() : "" %>" required><br>
    Salario: <input type="number" name="salario" value="<%= emp != null ? emp.getSalary() : "" %>" required><br>
    Departamento: <input type="number" name="departamentoId" value="<%= emp != null ? emp.getDepartmentId() : "" %>" required><br>
    Fecha contratación: <input type="date" name="hireDate" value="<%= emp != null ? new java.text.SimpleDateFormat("yyyy-MM-dd").format(emp.getHireDate()) : "" %>" required><br><br>

    <button type="submit"><%= emp != null ? "Actualizar" : "Crear" %></button>
</form>
</body>
</html>

