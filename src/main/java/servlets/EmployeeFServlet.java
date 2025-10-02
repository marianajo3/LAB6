package servlets;

import beans.employees;
import daos.DaoEmployee;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/employee/forward")
public class EmployeeFServlet extends HttpServlet {

    private DaoEmployee dao = new DaoEmployee();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idParam = req.getParameter("id");

        if (idParam != null) {
            int id = Integer.parseInt(idParam);
            employees empleado = dao.obtenerPorId(id);
            req.setAttribute("empleado", empleado);
        }

        req.getRequestDispatcher("/WEB-INF/views/employeeForm.jsp").forward(req, resp);
    }
}

