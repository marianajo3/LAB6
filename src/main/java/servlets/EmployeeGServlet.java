package servlets;

import beans.employees;
import daos.DaoEmployee;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;

@WebServlet("/employee/save")
public class EmployeeGServlet extends HttpServlet {

    private DaoEmployee dao = new DaoEmployee();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            int id = req.getParameter("id") != null && !req.getParameter("id").isEmpty()
                    ? Integer.parseInt(req.getParameter("id"))
                    : 0;

            String nombre = req.getParameter("nombre");
            String email = req.getParameter("email");
            String jobId = req.getParameter("jobId");
            BigDecimal salario = new BigDecimal(req.getParameter("salario"));
            int depto = Integer.parseInt(req.getParameter("departamentoId"));
            Date fecha = new SimpleDateFormat("yyyy-MM-dd").parse(req.getParameter("hireDate"));

            employees e = new employees();
            e.setFullNameEmployee(nombre);
            e.setEmail(email);
            e.setJobId(jobId);
            e.setSalary(salario);
            e.setDepartmentId(depto);
            e.setHireDate(fecha);

            if (id > 0) {
                dao.actualizar(id, e);
            } else {
                dao.registrar(e);
            }

            resp.sendRedirect(req.getContextPath() + "/home");
        } catch (Exception ex) {
            throw new ServletException(ex);
        }
    }
}

